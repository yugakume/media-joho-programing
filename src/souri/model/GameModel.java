// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/**
 * ゲームの進行を管理する Model の中心。
 * 手番・移動・マスとカードの効果の反映・期末（疑惑・総選挙・政権・役職・収支）・終了を扱う。
 * 画面（Swing）のことは一切知らず、変化は GameListener で通知する。
 */
public final class GameModel {
    private final GameContent content;
    private final Dice dice;
    private final List<GameListener> listeners = new ArrayList<GameListener>();

    private Phase phase = Phase.NOT_STARTED;
    private GameSettings settings;
    private final List<Politician> players = new ArrayList<Politician>();
    private List<Square> board = Collections.emptyList();
    private final LinkedList<Card> deck = new LinkedList<Card>();
    private final List<Card> discardPile = new ArrayList<Card>();
    private int current;
    private int turnCount;
    private int term;
    private boolean rolled;
    private boolean dissolved;
    private Party rulingParty = Party.AOZORA;
    private TermResult lastTermResult;
    private GameResult gameResult;

    /**
     * @param content 盤面・山札・出自・役職を渡す中身（金子の実装）
     * @param dice 乱数（デモ・確認用に出目を固定できる）
     */
    public GameModel(GameContent content, Dice dice) {
        if (content == null || dice == null) {
            throw new IllegalArgumentException("content と dice は必須");
        }
        this.content = content;
        this.dice = dice;
    }

    // ================= 通知の登録 =================

    /** 通知を受け取る相手を登録する（View が呼ぶ）。 */
    public void addGameListener(GameListener l) {
        listeners.add(l);
    }

    /** 通知の登録を外す。 */
    public void removeGameListener(GameListener l) {
        listeners.remove(l);
    }

    // ================= 操作（Controller が呼ぶ） =================

    /** ゲームを始める。4人の党は、前の2人が青空党（最初の与党）、後の2人が若葉党【仮】。 */
    public void startGame(GameSettings s) {
        if (phase != Phase.NOT_STARTED && phase != Phase.GAME_OVER) {
            throw new IllegalStateException("ゲームの途中では開始できない: " + phase);
        }
        settings = s;
        players.clear();
        PostCatalog posts = content.postCatalog();
        for (int i = 0; i < Balance.PLAYERS; i++) {
            Party party = i < Balance.PLAYERS / 2 ? Party.AOZORA : Party.WAKABA;
            players.add(new Politician(i, s.getNames().get(i), party, posts.rankAndFile(), s.getInitialWins()));
        }
        rulingParty = Party.AOZORA;
        for (Politician p : players) {
            p.setRuling(p.getParty() == rulingParty);
        }
        board = Collections.unmodifiableList(new ArrayList<Square>(content.createBoard()));
        if (board.isEmpty()) {
            throw new IllegalStateException("盤面にマスがない");
        }
        deck.clear();
        discardPile.clear();
        deck.addAll(shuffle(content.createDeck()));
        for (Politician p : players) {
            for (int k = 0; k < Balance.INITIAL_HAND; k++) {
                drawCard(p, false);
            }
        }
        current = 0;
        turnCount = 0;
        term = 1;
        rolled = false;
        dissolved = false;
        lastTermResult = null;
        gameResult = null;
        phase = Phase.GACHA;
        updateTopPower();
        fireStateChanged();
    }

    /** 生まれガチャを引く（1人1回）。4人とも引き終わると手番が始まる。 */
    public Background drawBackground(int playerIndex) {
        requirePhase(Phase.GACHA);
        Politician p = player(playerIndex);
        if (p.getBackground() != null) {
            throw new IllegalStateException(p.getName() + "はもうガチャを引いた");
        }
        List<Background> candidates = content.backgroundCandidates();
        if (candidates.isEmpty()) {
            throw new IllegalStateException("ガチャの候補がない");
        }
        Background bg = candidates.get(dice.nextInt(candidates.size()));
        p.setBackground(bg);
        p.addPower(bg.initialPowerBonus());
        p.addFunds(bg.initialFundsDelta());
        fireEvent(new GameEvent(GameEvent.Kind.GACHA, p, null, bg.getId(),
                p.getName() + "の出自は「" + bg.getName() + "」（" + bg.getCharacter() + "）", null));
        boolean allDrawn = true;
        for (Politician q : players) {
            if (q.getBackground() == null) {
                allDrawn = false;
            }
        }
        if (allDrawn) {
            phase = Phase.PLAYING;
        }
        fireStateChanged();
        return bg;
    }

    /** 今の手番の人がサイコロを振って進み、止まったマスの効果を反映する。出目を返す。 */
    public int rollDice() {
        requirePhase(Phase.PLAYING);
        if (rolled) {
            throw new IllegalStateException("このターンはもうサイコロを振った");
        }
        Politician p = players.get(current);
        int roll = dice.roll();
        rolled = true;
        fireDiceRolled(p, roll);

        int from = p.getPosition();
        int to = (from + roll) % board.size();
        p.setPosition(to);
        fireMoved(p, from, to);
        if (from + roll >= board.size()) {
            p.addFunds(Balance.LAP_BONUS_FUNDS);
            fireEvent(new GameEvent(GameEvent.Kind.LAP, p, null, null,
                    p.getName() + "は地元に帰った（資金+" + Balance.LAP_BONUS_FUNDS + "）", null));
        }

        Square sq = board.get(to);
        Effect e = sq.onLanded(p, roll);
        applyEffect(p, null, e);
        fireEvent(new GameEvent(GameEvent.Kind.SQUARE, p, null, sq.getId(), e.getMessage(), e));
        afterEffect(p, e);
        updateTopPower();
        fireStateChanged();
        return roll;
    }

    /**
     * 今の手番の人が手札のカードを使う。
     * @param handIndex 手札の何枚目か（0 から）
     * @param targetIndex 相手の番号（相手がいないカードは -1）
     * @return 使えたら true。使えなければ何も変えずに false（理由は CARD_REJECTED の通知）
     */
    public boolean playCard(int handIndex, int targetIndex) {
        requirePhase(Phase.PLAYING);
        Politician p = players.get(current);
        if (handIndex < 0 || handIndex >= p.handSize()) {
            throw new IllegalArgumentException("手札の番号が不正: " + handIndex);
        }
        Politician target = targetIndex < 0 ? null : player(targetIndex);
        Card c = p.getHand().get(handIndex);
        if (!c.canUse(p, target)) {
            fireEvent(new GameEvent(GameEvent.Kind.CARD_REJECTED, p, target, c.getId(),
                    c.unavailableReason(p, target), null));
            return false;
        }
        Effect e = c.play(p, target);
        p.removeCard(handIndex);
        discardPile.add(c);
        applyEffect(p, target, e);
        fireEvent(new GameEvent(GameEvent.Kind.CARD, p, target, c.getId(), e.getMessage(), e));
        afterEffect(p, e);
        updateTopPower();
        fireStateChanged();
        return true;
    }

    /** 手番を終えて次の人へ。4人×3ターンが終わると期末になる。 */
    public void endTurn() {
        requirePhase(Phase.PLAYING);
        if (!rolled) {
            throw new IllegalStateException("サイコロを振ってから手番を終える");
        }
        turnCount++;
        rolled = false;
        if (turnCount >= Balance.PLAYERS * Balance.TURNS_PER_TERM) {
            phase = Phase.TERM_END;
        } else {
            current = turnCount % Balance.PLAYERS;
        }
        fireStateChanged();
    }

    /** 期末に、その人が総選挙に使う資金を決める（0〜持っている資金）。 */
    public void setElectionFund(int playerIndex, int amount) {
        requirePhase(Phase.TERM_END);
        Politician p = player(playerIndex);
        if (amount < 0 || amount > p.getFunds()) {
            throw new IllegalArgumentException("選挙資金は0〜" + p.getFunds() + ": " + amount);
        }
        p.setElectionFund(amount);
        fireStateChanged();
    }

    /**
     * 期末の処理をまとめて行う：疑惑の判定 → 総選挙 → 政権の判定 → 役職の決定 → 収支。
     * 1期に1回だけ呼べる（2回目は局面が違うので例外。二重加算を防ぐ）。
     */
    public TermResult resolveTermEnd() {
        requirePhase(Phase.TERM_END);
        List<String> messages = new ArrayList<String>();
        int n = players.size();
        boolean[] arrested = new boolean[n];
        List<List<String>> exposed = new ArrayList<List<String>>();
        for (int i = 0; i < n; i++) {
            exposed.add(new ArrayList<String>());
        }

        // 1. 疑惑の判定（発覚したらマークを外して罰を反映）
        for (Politician p : players) {
            for (Suspicion s : new ArrayList<Suspicion>(p.getSuspicions())) {
                if (s.isExposedAtTermEnd(dice.roll())) {
                    p.removeSuspicion(s);
                    p.addPower(s.getPowerPenalty());
                    if (s.confiscatesAllFunds()) {
                        p.setFunds(0);
                    }
                    if (s.causesImmediateRonin()) {
                        arrested[p.getIndex()] = true;
                    }
                    exposed.get(p.getIndex()).add(s.getName());
                    messages.add(p.getName() + "の「" + s.getName() + "」が発覚した！");
                }
            }
        }

        // 2. 総選挙（サイコロ2個＋補正 ≧ 当選ライン）
        boolean[] elected = new boolean[n];
        int[] rolls = new int[n];
        int[] bonuses = new int[n];
        for (Politician p : players) {
            int i = p.getIndex();
            int fund = p.getElectionFund();
            int bonus = p.getElectionBonus()
                    + p.getBackground().electionBonus(term)
                    + p.getPower() / Balance.POWER_PER_ELECTION_BONUS
                    + fund / Balance.FUNDS_PER_ELECTION_BONUS
                    + (p.isRonin() ? Balance.RONIN_BONUS : (p.getWins() > 0 ? Balance.INCUMBENT_BONUS : 0));
            p.addFunds(-fund);
            p.setElectionFund(0);
            p.resetElectionBonus();
            bonuses[i] = bonus;
            if (arrested[i]) {
                elected[i] = false;
                messages.add(p.getName() + "は逮捕され、選挙に出られなかった");
            } else {
                rolls[i] = dice.roll() + dice.roll();
                elected[i] = rolls[i] + bonus >= Balance.ELECTION_LINE;
                messages.add(p.getName() + "：サイコロ" + rolls[i] + "＋補正" + bonus + " → "
                        + (elected[i] ? "当選" : "落選"));
            }
            if (elected[i]) {
                p.addWin();
                p.setRonin(false);
            } else {
                p.setRonin(true);
            }
        }

        // 3. 政権の判定（当選した議員の権力を党ごとに合計。同点なら与党のまま）
        int[] partyPower = new int[Party.values().length];
        for (Politician p : players) {
            if (elected[p.getIndex()]) {
                partyPower[p.getParty().ordinal()] += p.getPower();
            }
        }
        Party oldRuling = rulingParty;
        Party challenger = oldRuling.other();
        if (partyPower[challenger.ordinal()] > partyPower[oldRuling.ordinal()]) {
            rulingParty = challenger;
        }
        boolean regimeChanged = rulingParty != oldRuling;
        for (Politician p : players) {
            p.setRuling(p.getParty() == rulingParty);
        }
        if (regimeChanged) {
            messages.add("政権交代！ " + rulingParty.getDisplayName() + "が与党になった");
        } else {
            messages.add(rulingParty.getDisplayName() + "が与党を続ける");
        }

        // 4. 役職の決定
        assignPosts(elected);

        // 5. 収支（役職の権力＋当選回数、権力に応じた資金。政権交代のボーナス）
        List<TermResult.Entry> entries = new ArrayList<TermResult.Entry>();
        for (Politician p : players) {
            int i = p.getIndex();
            int powerGain = 0;
            if (elected[i]) {
                powerGain = p.getPost().powerPerTerm() + p.getWins() * Balance.POWER_PER_WIN
                        + p.getBackground().winPowerBonus();
                if (regimeChanged && p.getParty() == rulingParty) {
                    powerGain += Balance.REGIME_CHANGE_BONUS;
                }
            }
            int fundsGain = Balance.BASE_INCOME + p.getPower() / Balance.POWER_PER_INCOME
                    - p.getBackground().termMaintenanceCost();
            p.addPower(powerGain);
            p.addFunds(fundsGain);
            entries.add(new TermResult.Entry(p, elected[i], rolls[i], bonuses[i], exposed.get(i),
                    p.getPost().getName(), powerGain, fundsGain));
        }

        updateTopPower();
        lastTermResult = new TermResult(term, dissolved, entries, rulingParty, regimeChanged, messages);
        phase = Phase.TERM_RESULT;
        fireTermEnded(lastTermResult);
        fireStateChanged();
        return lastTermResult;
    }

    /** 期末の結果を見終わったら呼ぶ。最終期なら結果を出してゲーム終了、それ以外は次の期を始める。 */
    public void startNextTerm() {
        requirePhase(Phase.TERM_RESULT);
        if (term >= settings.getMaxTerms()) {
            phase = Phase.GAME_OVER;
            gameResult = new GameResult(ranking());
            fireGameOver(gameResult);
            fireStateChanged();
            return;
        }
        term++;
        turnCount = 0;
        current = 0;
        rolled = false;
        dissolved = false;
        phase = Phase.PLAYING;
        fireStateChanged();
    }

    // ================= 状態の取得（View が呼ぶ） =================

    /** 今の局面。 */
    public Phase getPhase() { return phase; }

    /** 4人の議員（読み取り専用）。 */
    public List<PoliticianInfo> getPlayers() {
        return Collections.<PoliticianInfo>unmodifiableList(players);
    }

    /** 今の手番の人（期末・終了後も最後の手番の人を返す）。 */
    public PoliticianInfo getCurrentPlayer() {
        return players.isEmpty() ? null : players.get(current);
    }

    /** 盤面のマス（読み取り専用）。 */
    public List<Square> getBoard() { return board; }

    /** 何期目か（1 から）。 */
    public int getTerm() { return term; }

    /** 全部で何期か。 */
    public int getMaxTerms() { return settings == null ? 0 : settings.getMaxTerms(); }

    /** この期で終わったターン数（0〜12）。 */
    public int getTurnsDoneInTerm() { return turnCount; }

    /** このターンでサイコロを振ったか（画面のボタンの有効・無効に使う）。 */
    public boolean hasRolled() { return rolled; }

    /** 今の与党。 */
    public Party getRulingParty() { return rulingParty; }

    /** 山札の残り枚数。 */
    public int getDeckSize() { return deck.size(); }

    /** 直前の期末の結果（まだなければ null）。 */
    public TermResult getLastTermResult() { return lastTermResult; }

    /** 最終結果（終了前は null）。 */
    public GameResult getGameResult() { return gameResult; }

    // ================= 内部の処理 =================

    private Politician player(int index) {
        if (index < 0 || index >= players.size()) {
            throw new IllegalArgumentException("議員の番号が不正: " + index);
        }
        return players.get(index);
    }

    private void requirePhase(Phase expected) {
        if (phase != expected) {
            throw new IllegalStateException("今は" + phase + "なので受け付けない（必要: " + expected + "）");
        }
    }

    /** 効果を反映する。0 未満にしない処理は Politician 側で1か所にまとめている。 */
    private void applyEffect(Politician user, Politician target, Effect e) {
        user.addPower(e.getPowerDelta());
        user.addFunds(e.getFundsDelta());
        user.addElectionBonus(e.getElectionBonusDelta());
        if (e.getAddedSuspicion() != null) {
            user.addSuspicion(e.getAddedSuspicion());
        }
        if (target != null) {
            target.addPower(e.getTargetPowerDelta());
            target.addFunds(e.getTargetFundsDelta());
            target.addElectionBonus(e.getTargetElectionBonusDelta());
        }
    }

    /** 効果の後に起きること（カードを引く・解散）。 */
    private void afterEffect(Politician p, Effect e) {
        for (int k = 0; k < e.getCardsToDraw(); k++) {
            drawCard(p, true);
        }
        if (e.isDissolution()) {
            dissolved = true;
            rolled = false;
            phase = Phase.TERM_END;
            fireEvent(new GameEvent(GameEvent.Kind.DISSOLUTION, p, null, e.getSourceId(),
                    p.getName() + "が解散！ すぐに総選挙になる", e));
        }
    }

    /** 山札から1枚引く。山札がなければ捨て札を混ぜ直す。手札があふれたら一番古いカードを捨てる【仮】。 */
    private void drawCard(Politician p, boolean notify) {
        if (deck.isEmpty() && !discardPile.isEmpty()) {
            deck.addAll(shuffle(discardPile));
            discardPile.clear();
        }
        if (deck.isEmpty()) {
            return;
        }
        Card c = deck.removeFirst();
        p.addCard(c);
        if (notify) {
            fireEvent(new GameEvent(GameEvent.Kind.DRAW, p, null, c.getId(),
                    p.getName() + "は「" + c.getName() + "」を引いた", null));
        }
        if (p.handSize() > Balance.HAND_LIMIT) {
            Card dropped = p.removeCard(0);
            discardPile.add(dropped);
            if (notify) {
                fireEvent(new GameEvent(GameEvent.Kind.DISCARD, p, null, dropped.getId(),
                        "手札があふれたので「" + dropped.getName() + "」を捨てた", null));
            }
        }
    }

    /**
     * 役職を決める【仮のルール。docs/contracts.md に記録】。
     * 各党の当選者を権力順（同点は番号順）に並べ、上から 総理→幹事長→大臣→委員長→ヒラ（野党は 党首→委員長→ヒラ）を試す。
     * 就けるかどうかは Post.isEligible（金子の役職データ）が決める。総理・党首は党内1位のみ（条件を満たさなければ空席）。
     * 総理・幹事長・党首は1人まで。落選した人は浪人。
     */
    private void assignPosts(boolean[] elected) {
        PostCatalog pc = content.postCatalog();
        List<Politician> ruling = new ArrayList<Politician>();
        List<Politician> opposition = new ArrayList<Politician>();
        for (Politician p : players) {
            if (!elected[p.getIndex()]) {
                p.setPost(pc.ronin());
                continue;
            }
            p.setPost(pc.rankAndFile()); // 前の期の役職を外してから決め直す
            if (p.isRuling()) {
                ruling.add(p);
            } else {
                opposition.add(p);
            }
        }
        Comparator<Politician> byPower = new Comparator<Politician>() {
            @Override
            public int compare(Politician a, Politician b) {
                if (a.getPower() != b.getPower()) {
                    return b.getPower() - a.getPower();
                }
                return a.getIndex() - b.getIndex();
            }
        };
        Collections.sort(ruling, byPower);
        Collections.sort(opposition, byPower);

        // 役職の条件は Post.isEligible（金子）に任せる。1人しか就けない役職は権力順に先着。
        for (int i = 0; i < ruling.size(); i++) {
            Politician p = ruling.get(i);
            p.setPost(firstEligible(p, true, i == 0, pc.primeMinister(), pc.secretaryGeneral(),
                    pc.minister(), pc.committeeChair(), pc.rankAndFile()));
        }
        for (int i = 0; i < opposition.size(); i++) {
            Politician p = opposition.get(i);
            p.setPost(firstEligible(p, false, i == 0, pc.oppositionLeader(),
                    pc.committeeChair(), pc.rankAndFile()));
        }
    }

    /** 候補を上から順に試し、条件を満たし空いている最初の役職を返す（総理・幹事長・党首は1人まで）。 */
    private Post firstEligible(Politician p, boolean ruling, boolean topInParty, Post... candidates) {
        for (Post post : candidates) {
            if (!post.isEligible(p.getWins(), true, ruling, topInParty)) {
                continue;
            }
            if (isSingleSeat(post) && isTaken(post)) {
                continue;
            }
            return post;
        }
        return content.postCatalog().rankAndFile();
    }

    private boolean isSingleSeat(Post post) {
        PostCatalog pc = content.postCatalog();
        return post == pc.primeMinister() || post == pc.secretaryGeneral() || post == pc.oppositionLeader();
    }

    private boolean isTaken(Post post) {
        for (Politician q : players) {
            if (q.getPost() == post) {
                return true;
            }
        }
        return false;
    }

    private void updateTopPower() {
        int max = Integer.MIN_VALUE;
        for (Politician p : players) {
            max = Math.max(max, p.getPower());
        }
        for (Politician p : players) {
            p.setTopPower(p.getPower() == max);
        }
    }

    private List<PoliticianInfo> ranking() {
        List<PoliticianInfo> list = new ArrayList<PoliticianInfo>(players);
        Collections.sort(list, new Comparator<PoliticianInfo>() {
            @Override
            public int compare(PoliticianInfo a, PoliticianInfo b) {
                if (a.getPower() != b.getPower()) {
                    return b.getPower() - a.getPower();
                }
                if (a.getFunds() != b.getFunds()) {
                    return b.getFunds() - a.getFunds();
                }
                return a.getIndex() - b.getIndex();
            }
        });
        return list;
    }

    private <T> List<T> shuffle(List<T> source) {
        List<T> list = new ArrayList<T>(source);
        for (int i = list.size() - 1; i > 0; i--) {
            int j = dice.nextInt(i + 1);
            T tmp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, tmp);
        }
        return list;
    }

    // ================= 通知 =================

    private List<GameListener> listenersCopy() {
        return new ArrayList<GameListener>(listeners);
    }

    private void fireStateChanged() {
        for (GameListener l : listenersCopy()) {
            l.onStateChanged();
        }
    }

    private void fireDiceRolled(PoliticianInfo who, int value) {
        for (GameListener l : listenersCopy()) {
            l.onDiceRolled(who, value);
        }
    }

    private void fireMoved(PoliticianInfo who, int from, int to) {
        for (GameListener l : listenersCopy()) {
            l.onMoved(who, from, to);
        }
    }

    private void fireEvent(GameEvent e) {
        for (GameListener l : listenersCopy()) {
            l.onEvent(e);
        }
    }

    private void fireTermEnded(TermResult r) {
        for (GameListener l : listenersCopy()) {
            l.onTermEnded(r);
        }
    }

    private void fireGameOver(GameResult r) {
        for (GameListener l : listenersCopy()) {
            l.onGameOver(r);
        }
    }
}
