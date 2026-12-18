// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import souri.model.Background;
import souri.model.Card;
import souri.model.Dice;
import souri.model.Effect;
import souri.model.GameContent;
import souri.model.GameEvent;
import souri.model.GameListener;
import souri.model.GameModel;
import souri.model.GameResult;
import souri.model.GameSettings;
import souri.model.Party;
import souri.model.Phase;
import souri.model.PoliticianInfo;
import souri.model.Post;
import souri.model.PostCatalog;
import souri.model.Square;
import souri.model.Suspicion;
import souri.model.TermResult;

/**
 * GUI なしで GameModel を確かめる確認用 main（提出 JAR には入れない）。
 * マス・カード・役職は、ここだけで使う仮のもの（本物は金子の子クラス）。
 * すべて通ると最後に OK を出し、失敗すると終了コード1で止まる。
 */
public final class CoreCheck {
    private static int checks;

    public static void main(String[] args) {
        try {
            checkTurnsAndTermEnd();
            checkNotificationOrder();
            checkCards();
            checkElectionAndPosts();
            checkRegimeChange();
            checkSuspicionArrest();
            checkDissolution();
            checkGameOver();
            checkBackgroundAndRonin();
            checkVacantPrimeMinister();
        } catch (RuntimeException e) {
            e.printStackTrace();
            System.out.println("NG: " + e.getMessage());
            System.exit(1);
        }
        System.out.println("OK（" + checks + "件）");
    }

    // ---------------- 確認項目 ----------------

    /** 4人×3ターンで期末になり、余計な操作は受け付けない。 */
    private static void checkTurnsAndTermEnd() {
        GameModel m = newGame(Dice.fixed(1), 3, 0);
        expect(m.getPhase() == Phase.PLAYING, "ガチャ後に手番が始まる");
        expectThrows(new Runnable() { public void run() { m_endTurn(m); } }, "サイコロ前の手番終了は不可");
        int[] order = new int[12];
        for (int t = 0; t < 12; t++) {
            order[t] = m.getCurrentPlayer().getIndex();
            m.rollDice();
            final GameModel mm = m;
            if (t == 0) {
                expectThrows(new Runnable() { public void run() { mm.rollDice(); } }, "1ターンに2回は振れない");
            }
            m.endTurn();
        }
        expect(Arrays.equals(order, new int[] {0, 1, 2, 3, 0, 1, 2, 3, 0, 1, 2, 3}), "手番は0→1→2→3を3周");
        expect(m.getPhase() == Phase.TERM_END, "12ターンで期末");
        expectThrows(new Runnable() { public void run() { m_roll(m); } }, "期末はサイコロ不可");
        // 出目1で3周 → 全員位置3、マス「演説（+3）」に3回止まる
        for (PoliticianInfo p : m.getPlayers()) {
            expect(p.getPosition() == 3, p.getName() + "の位置が3");
            expect(p.getPower() == 10 + 3 * 1, p.getName() + "の権力が13（演説は位置1のみ）");
        }
        log("手番と期末");
    }

    /** 通知は「サイコロ→移動→マス→状態変更」の順に届く。 */
    private static void checkNotificationOrder() {
        GameModel m = newGame(Dice.fixed(1), 3, 0);
        final List<String> got = new ArrayList<String>();
        m.addGameListener(new RecordingListener(got));
        m.rollDice();
        expect(got.equals(Arrays.asList("dice", "moved", "event:SQUARE", "state")), "通知の順番: " + got);
        log("通知の順番");
    }

    /** カード：使えないときは何も変わらない。使えたら手札が減る。0 未満にならない。 */
    private static void checkCards() {
        GameModel m = newGame(Dice.fixed(2), 3, 0, "slash");
        PoliticianInfo me = m.getCurrentPlayer();
        int hand = me.getHand().size();
        int power = me.getPower();
        int slashIndex = indexOf(me, "slash");
        // 相手が必要なカードを相手なしで使う → 失敗、何も変わらない
        final List<String> got = new ArrayList<String>();
        m.addGameListener(new RecordingListener(got));
        expect(!m.playCard(slashIndex, -1), "相手なしでは使えない");
        expect(got.contains("event:CARD_REJECTED"), "使えない理由が通知される");
        expect(me.getHand().size() == hand && me.getPower() == power, "使えなかったら何も変わらない");
        // 相手の権力 −50 → 0 で止まる
        PoliticianInfo enemy = m.getPlayers().get(2);
        expect(m.playCard(slashIndex, 2), "相手を選べば使える");
        expect(enemy.getPower() == 0, "権力は0で止まる（" + enemy.getPower() + "）");
        expect(me.getHand().size() == hand - 1, "使ったカードは手札から減る");
        log("カード");
    }

    /** 総選挙と役職：当選回数の条件を満たす与党の権力1位が総理。 */
    private static void checkElectionAndPosts() {
        // 出目6固定：全員当選（6+6+補正 ≧ 7）。初期の当選回数5 → 当選して6回 → 総理の条件を満たす
        GameModel m = newGame(Dice.fixed(6), 3, 5);
        playTerm(m);
        TermResult r = m.resolveTermEnd();
        expect(r.getTerm() == 1, "1期目の結果");
        for (TermResult.Entry e : r.getEntries()) {
            expect(e.isElected(), e.getPolitician().getName() + "は当選");
            expect(e.getPolitician().getWins() == 6, "当選回数が6");
        }
        // 出目6・盤面6マス → 全員スタートに戻るだけで権力は同じ → 両党同点
        expect(!r.isRegimeChanged() && m.getRulingParty() == Party.AOZORA, "同点なら与党はそのまま");
        PoliticianInfo p0 = m.getPlayers().get(0);
        PoliticianInfo p1 = m.getPlayers().get(1);
        PoliticianInfo p2 = m.getPlayers().get(2);
        expect(p0.getPost().getName().equals("総理大臣"), "与党で手番が先の人（同点）が総理: " + p0.getPost().getName());
        expect(p1.getPost().getName().equals("幹事長"), "与党の2人目は幹事長: " + p1.getPost().getName());
        expect(p2.getPost().getName().equals("野党党首"), "野党の1人目は党首: " + p2.getPost().getName());
        expect(r.getEntries().get(0).getPowerGain() == 30 + 6 * 2, "総理の期末加算は30＋当選6回×2");
        final GameModel mm = m;
        expectThrows(new Runnable() { public void run() { mm.resolveTermEnd(); } }, "期末の処理は1回だけ（二重加算しない）");
        log("総選挙と役職");
    }

    /** 野党の権力の合計が与党を上回ると政権交代。 */
    private static void checkRegimeChange() {
        GameModel m = newGame(Dice.fixed(2), 3, 0);
        // 若葉党（2・3番）の権力を、強化カードで上げる：手番0〜3を一回ずつ回して3番まで来たら使う
        for (int t = 0; t < 4; t++) {
            PoliticianInfo cur = m.getCurrentPlayer();
            if (cur.getParty() == Party.WAKABA) {
                m.playCard(indexOf(cur, "boost"), -1);
            }
            m.rollDice();
            m.endTurn();
        }
        while (m.getPhase() == Phase.PLAYING) {
            m.rollDice();
            m.endTurn();
        }
        // 出目2固定 → 2+2＋補正。全員の補正を選挙資金で上げて当選させる（資金20→+4）
        for (int i = 0; i < 4; i++) {
            m.setElectionFund(i, 15);
        }
        TermResult r = m.resolveTermEnd();
        expect(r.isRegimeChanged(), "政権交代が起きる");
        expect(m.getRulingParty() == Party.WAKABA, "若葉党が与党になる");
        expect(m.getPlayers().get(2).isRuling() && !m.getPlayers().get(0).isRuling(), "与党の印が入れ替わる");
        log("政権交代");
    }

    /** 逮捕つきの疑惑が発覚すると、選挙に出られず浪人・資金没収。 */
    private static void checkSuspicionArrest() {
        GameModel m = newGame(Dice.fixed(1), 3, 0, "bribe");
        PoliticianInfo me = m.getCurrentPlayer();
        m.playCard(indexOf(me, "bribe"), -1);
        expect(me.getSuspicions().size() == 1, "疑惑マークがつく");
        playTerm(m);
        TermResult r = m.resolveTermEnd();
        TermResult.Entry e = r.getEntries().get(me.getIndex());
        expect(!e.isElected() && me.isRonin(), "逮捕で浪人");
        expect(me.getSuspicions().isEmpty(), "発覚したマークは外れる");
        expect(e.getExposedSuspicions().contains("賄賂疑惑"), "結果に発覚が載る");
        expect(me.getPost().getName().equals("浪人"), "役職は浪人");
        log("疑惑と逮捕");
    }

    /** 解散カードで、ターンが残っていてもすぐ期末になる。 */
    private static void checkDissolution() {
        GameModel m = newGame(Dice.fixed(3), 3, 0, "dissolve");
        PoliticianInfo me = m.getCurrentPlayer();
        m.playCard(indexOf(me, "dissolve"), -1);
        expect(m.getPhase() == Phase.TERM_END, "解散で期末");
        TermResult r = m.resolveTermEnd();
        expect(r.isDissolved(), "結果に解散が記録される");
        log("解散");
    }

    /** 最終期の結果のあとでゲーム終了。順位は権力の多い順。 */
    private static void checkGameOver() {
        GameModel m = newGame(Dice.fixed(4, 5, 6), 2, 0);
        final GameResult[] result = new GameResult[1];
        m.addGameListener(new RecordingListener(new ArrayList<String>()) {
            @Override
            public void onGameOver(GameResult r) {
                result[0] = r;
            }
        });
        for (int term = 1; term <= 2; term++) {
            expect(m.getTerm() == term, term + "期目");
            playTerm(m);
            m.resolveTermEnd();
            m.startNextTerm();
        }
        expect(m.getPhase() == Phase.GAME_OVER, "2期でゲーム終了");
        expect(result[0] != null, "終了が通知される");
        List<PoliticianInfo> rank = result[0].getRanking();
        for (int i = 1; i < rank.size(); i++) {
            expect(rank.get(i - 1).getPower() >= rank.get(i).getPower(), "権力の多い順");
        }
        log("ゲーム終了と順位");
    }

    /** 出自の補正（開始時・期末の維持費）と、浪人はカードを使えないこと。 */
    private static void checkBackgroundAndRonin() {
        GameModel m = newGame(Dice.fixed(1), 3, 0, "bribe", BOSS);
        PoliticianInfo me = m.getCurrentPlayer();
        expect(me.getPower() == 15, "領袖は開始時の権力+5（" + me.getPower() + "）");
        m.playCard(indexOf(me, "bribe"), -1); // 期末に逮捕されて浪人になる
        playTerm(m);
        TermResult r = m.resolveTermEnd();
        PoliticianInfo other = m.getPlayers().get(1);
        TermResult.Entry eo = r.getEntries().get(1);
        int expectedFunds = 5 + (other.getPower() - eo.getPowerGain()) / 10 - 3;
        expect(eo.getFundsGain() == expectedFunds, "期末の資金＝5＋権力/10−維持費3（" + eo.getFundsGain() + "）");
        m.startNextTerm();
        // 1期目の最初の手番は0番（逮捕された人）なので、2期目も0番から
        expect(m.getCurrentPlayer().getIndex() == me.getIndex() && me.isRonin(), "浪人の手番");
        int hand = me.getHand().size();
        expect(!m.playCard(indexOf(me, "bribe"), -1), "浪人はカードを使えない");
        expect(me.getHand().size() == hand, "使えなかったら手札は減らない");
        log("出自の補正と浪人");
    }

    /** 与党の権力1位が当選回数の条件を満たさないと、総理は空席になる。 */
    private static void checkVacantPrimeMinister() {
        // 当選回数0から → 当選して1回。総理（6回）も幹事長（5回）も大臣（4回）も委員長（2回）も無理 → 全員ヒラ
        GameModel m = newGame(Dice.fixed(6), 3, 0);
        playTerm(m);
        m.resolveTermEnd();
        for (PoliticianInfo p : m.getPlayers()) {
            expect(p.getPost().getName().equals("ヒラ議員"), p.getName() + "はヒラ（" + p.getPost().getName() + "）");
        }
        log("総理の空席");
    }

    // ---------------- 確認用の仮の中身 ----------------

    private static GameModel newGame(Dice dice, int terms, int initialWins) {
        return newGame(dice, terms, initialWins, "boost");
    }

    /** 山札を cardId のカードだけで作る（混ぜても手札の中身が決まるように）。 */
    private static GameModel newGame(Dice dice, int terms, int initialWins, String cardId) {
        return newGame(dice, terms, initialWins, cardId, PLAIN);
    }

    private static GameModel newGame(Dice dice, int terms, int initialWins, String cardId, Background bg) {
        GameModel m = new GameModel(new StubContent(cardId, bg), dice);
        m.startGame(new GameSettings(Arrays.asList("あ", "い", "う", "え"), terms, initialWins));
        for (int i = 0; i < 4; i++) {
            m.drawBackground(i);
        }
        return m;
    }

    private static void playTerm(GameModel m) {
        while (m.getPhase() == Phase.PLAYING) {
            m.rollDice();
            m.endTurn();
        }
    }

    private static int indexOf(PoliticianInfo p, String cardId) {
        List<Card> hand = p.getHand();
        for (int i = 0; i < hand.size(); i++) {
            if (hand.get(i).getId().equals(cardId)) {
                return i;
            }
        }
        throw new AssertionError(p.getName() + "の手札に " + cardId + " がない");
    }

    /** 盤面：0=スタート（何もなし）、1=演説（権力+3）、2〜5=何もなし。山札：各人に配る固定の手札。 */
    private static final class StubContent implements GameContent {
        private final String cardId;
        private final Background background;

        StubContent(String cardId, Background background) {
            this.cardId = cardId;
            this.background = background;
        }

        @Override
        public List<Square> createBoard() {
            List<Square> b = new ArrayList<Square>();
            b.add(plain("start", "スタート"));
            b.add(new Square("speech", "演説") {
                @Override
                protected Effect baseEffect(PoliticianInfo p, int roll) {
                    return Effect.self(getId(), p.getName() + "が演説した", 3, 0);
                }
            });
            for (int i = 2; i < 6; i++) {
                b.add(plain("plain" + i, "空き地"));
            }
            return b;
        }

        @Override
        public List<Card> createDeck() {
            // 手札2枚×4人＋引く分。全部同じカードなので、混ぜても誰の手札にも cardId がある。
            List<Card> d = new ArrayList<Card>();
            for (int i = 0; i < 16; i++) {
                if (cardId.equals("slash")) {
                    d.add(slash());
                } else if (cardId.equals("bribe")) {
                    d.add(bribe());
                } else if (cardId.equals("dissolve")) {
                    d.add(dissolve());
                } else {
                    d.add(boost());
                }
            }
            return d;
        }

        @Override
        public List<Background> backgroundCandidates() {
            List<Background> list = new ArrayList<Background>();
            list.add(background);
            return list;
        }

        @Override
        public PostCatalog postCatalog() {
            return CATALOG;
        }
    }

    private static Square plain(String id, String name) {
        return new Square(id, name) {
            @Override
            protected Effect baseEffect(PoliticianInfo p, int roll) {
                return Effect.self(getId(), "何も起きない", 0, 0);
            }
        };
    }

    private static Card slash() {
        return new Card("slash", "大打撃", true) {
            @Override
            public String getDescription() { return "確認用"; }
            @Override
            protected Effect effect(PoliticianInfo u, PoliticianInfo t) {
                return new Effect(getId(), t.getName() + "に大打撃", true, -50, 0, 0);
            }
        };
    }

    private static Card boost() {
        return new Card("boost", "大躍進", false) {
            @Override
            public String getDescription() { return "確認用"; }
            @Override
            protected Effect effect(PoliticianInfo u, PoliticianInfo t) {
                return Effect.self(getId(), u.getName() + "が大躍進", 40, 0);
            }
        };
    }

    private static Card bribe() {
        return new Card("bribe", "賄賂の誘惑", false) {
            @Override
            public String getDescription() { return "確認用"; }
            @Override
            protected Effect effect(PoliticianInfo u, PoliticianInfo t) {
                return new Effect(getId(), "賄賂を受け取った", false, 10, 15, 0, 0, 0, 0, ARREST);
            }
        };
    }

    private static Card dissolve() {
        return new Card("dissolve", "解散", false) {
            @Override
            public String getDescription() { return "確認用"; }
            @Override
            protected Effect effect(PoliticianInfo u, PoliticianInfo t) {
                return Effect.dissolve(getId(), "解散");
            }
        };
    }

    /** 期末に必ず発覚し、逮捕される疑惑（確認用）。 */
    private static final Suspicion ARREST = new Suspicion("bribe_suspicion", "賄賂疑惑") {
        @Override public boolean isExposedAtTermEnd(int roll) { return true; }
        @Override public boolean isExposedByInvestigation(int roll) { return true; }
        @Override public int getPowerPenalty() { return -40; }
        @Override public boolean confiscatesAllFunds() { return true; }
        @Override public boolean causesImmediateRonin() { return true; }
    };

    /** 補正なしの出自。 */
    private static final Background PLAIN = new Background("plain", "ふつう", "名無し 太郎") {
        @Override public String getDescription() { return "補正なし"; }
    };

    /** 派閥領袖ふう：開始時の権力+5、期末の維持費3。 */
    private static final Background BOSS = new Background("boss", "領袖", "名無し 次郎") {
        @Override public String getDescription() { return "確認用"; }
        @Override public int initialPowerBonus() { return 5; }
        @Override public int termMaintenanceCost() { return 3; }
    };

    /**
     * 確認用の役職。条件は金子の isEligible と同じ形にする。
     * ruling：null＝与野党どちらでも、top：党内1位が必要か。
     */
    private static Post post(final String name, int wins, int power, final boolean minister,
            final Boolean ruling, final boolean top) {
        return new Post(name, name, wins, power) {
            @Override public boolean isMinisterOrAbove() { return minister; }
            @Override public boolean isEligible(int w, boolean elected, boolean isRuling, boolean topInParty) {
                return elected && (ruling == null || ruling == isRuling) && (!top || topInParty)
                        && w >= getRequiredWins();
            }
        };
    }

    private static final PostCatalog CATALOG = new PostCatalog() {
        private final Post pm = post("総理大臣", 6, 30, true, Boolean.TRUE, true);
        private final Post sg = post("幹事長", 5, 15, false, Boolean.TRUE, false);
        private final Post mi = post("大臣", 4, 12, true, Boolean.TRUE, false);
        private final Post ol = post("野党党首", 4, 15, false, Boolean.FALSE, true);
        private final Post cc = post("委員長", 2, 6, false, null, false);
        private final Post rf = post("ヒラ議員", 0, 2, false, null, false);
        private final Post rn = new Post("浪人", "浪人", 0, 0) {
            @Override public boolean isRonin() { return true; }
            @Override public boolean isEligible(int w, boolean elected, boolean r, boolean t) { return !elected; }
        };
        @Override public Post primeMinister() { return pm; }
        @Override public Post secretaryGeneral() { return sg; }
        @Override public Post minister() { return mi; }
        @Override public Post oppositionLeader() { return ol; }
        @Override public Post committeeChair() { return cc; }
        @Override public Post rankAndFile() { return rf; }
        @Override public Post ronin() { return rn; }
    };

    // ---------------- 小道具 ----------------

    private static class RecordingListener implements GameListener {
        private final List<String> log;

        RecordingListener(List<String> log) {
            this.log = log;
        }

        @Override public void onStateChanged() { log.add("state"); }
        @Override public void onDiceRolled(PoliticianInfo who, int value) { log.add("dice"); }
        @Override public void onMoved(PoliticianInfo who, int from, int to) { log.add("moved"); }
        @Override public void onEvent(GameEvent event) { log.add("event:" + event.getKind()); }
        @Override public void onTermEnded(TermResult result) { log.add("term"); }
        @Override public void onGameOver(GameResult result) { log.add("over"); }
    }

    private static void m_endTurn(GameModel m) { m.endTurn(); }
    private static void m_roll(GameModel m) { m.rollDice(); }

    private static void expect(boolean ok, String what) {
        checks++;
        if (!ok) {
            throw new AssertionError("確認に失敗: " + what);
        }
    }

    private static void expectThrows(Runnable r, String what) {
        checks++;
        try {
            r.run();
        } catch (IllegalStateException e) {
            return;
        } catch (IllegalArgumentException e) {
            return;
        }
        throw new AssertionError("例外にならなかった: " + what);
    }

    private static void log(String name) {
        System.out.println("通過: " + name);
    }
}
