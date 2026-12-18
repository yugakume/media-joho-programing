// 担当：金子
package content;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * マス5種・カード9種・出自6種・役職7種の効果と境界値を GUI なしで確認する main。
 * 共通の型から呼び、境界値と説明文の照合結果を表示する。失敗すると終了コード1。
 */
public final class ContentCheck {
    private static final int P0 = KariPlayer.INITIAL_POWER;
    private static final int F0 = KariPlayer.INITIAL_FUNDS;
    private static int failures;

    public static void main(String[] args) {
        System.out.println("== マス（共通の型 Square から呼ぶ）==");
        checkSpeech();
        checkSquares();
        System.out.println("== 出自6種（初期補正・選挙補正・マス倍率）==");
        checkBackgrounds();
        System.out.println("== 役職7種（当選回数・当落・与野党の境界値）==");
        checkPosts();
        System.out.println("== カード9種（成功・使用不可・浪人・役職・当選回数の境界値）==");
        checkCards();
        System.out.println("== 説明文と効果の一致照合 ==");
        checkDescriptionsMatchEffects();
        System.out.println("== まめちしき（データファイル）==");
        checkTrivia(args.length > 0 ? args[0] : "resources/souri/data/trivia.txt");
        if (failures > 0) {
            System.out.println("NG: " + failures + "件");
            System.exit(1);
        }
        System.out.println("OK");
    }

    static void checkSpeech() {
        KariPlayer p = new KariPlayer("議員A", true, null);
        land(new SpeechSquare(), p, 1);
        expect("演説で権力+3", p.getPower() == P0 + 3);
        expect("演説で資金は変わらない", p.getFunds() == F0);
    }

    static void checkSquares() {
        List<Square> board = Arrays.asList(new SpeechSquare(), new SupportersSquare(),
                new CommitteeSquare(), new PlenarySquare(), new MediaSquare());
        expect("マスは5種類", board.size() == 5);

        KariPlayer a = landNew(new SupportersSquare(), true, null, 1);
        expect("支援者の集まりで資金+5", a.getFunds() == F0 + 5 && a.getPower() == P0);

        KariPlayer c1 = landNew(new CommitteeSquare(), true, null, 1);
        KariPlayer c6 = landNew(new CommitteeSquare(), true, null, 6);
        expect("委員会は出目1で権力+1", c1.getPower() == P0 + 1);
        expect("委員会は出目6で権力+6", c6.getPower() == P0 + 6);

        KariPlayer ruling = landNew(new PlenarySquare(), true, null, 3);
        KariPlayer opposition = landNew(new PlenarySquare(), false, null, 3);
        expect("本会議：与党は権力+5", ruling.getPower() == P0 + 5 && ruling.getFunds() == F0);
        expect("本会議：野党は資金+3", opposition.getFunds() == F0 + 3 && opposition.getPower() == P0);

        KariPlayer good = landNew(new MediaSquare(), true, null, 4);
        KariPlayer bad = landNew(new MediaSquare(), true, null, 3);
        expect("メディア：出目4で権力+4", good.getPower() == P0 + 4);
        expect("メディア：出目3で権力-2", bad.getPower() == P0 - 2);

        boolean rejected = false;
        try {
            new SpeechSquare().onLanded(a, 7);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        expect("出目7は受け付けない", rejected);
    }

    /** 出自6種の初期補正・選挙補正（1〜3回目境界値）・マス倍率を確認する。 */
    static void checkBackgrounds() {
        Background activist = new ActivistBackground();
        Background bureaucrat = new BureaucratBackground();
        Background boss = new FactionBossBackground();
        Background thoroughbred = new ThoroughbredBackground();
        Background talent = new TalentBackground();
        Background selfMade = new SelfMadeBackground();

        List<Background> all = Arrays.asList(boss, thoroughbred, bureaucrat, talent, selfMade, activist);
        expect("出自は6種類", all.size() == 6);

        expect("市民活動家：演説2倍で権力+6", landNew(new SpeechSquare(), true, activist, 1).getPower() == P0 + 6);
        expect("市民活動家：支援者半分で資金+2（切り捨て）",
                landNew(new SupportersSquare(), true, activist, 1).getFunds() == F0 + 2);
        expect("官僚出身：委員会2倍（出目4で+8）",
                landNew(new CommitteeSquare(), true, bureaucrat, 4).getPower() == P0 + 8);
        expect("官僚出身：メディア半分（+4→+2）",
                landNew(new MediaSquare(), true, bureaucrat, 5).getPower() == P0 + 2);

        KariPlayer pBoss = new KariPlayer("大門", true, boss);
        expect("派閥領袖：初期権力+10、期末維持費3",
                pBoss.getPower() == P0 + 10 && boss.termMaintenanceCost() == 3);

        expect("サラブレッド：1回目の選挙+2", thoroughbred.electionBonus(1) == 2);
        expect("サラブレッド：2回目の選挙+2", thoroughbred.electionBonus(2) == 2);
        expect("サラブレッド：3回目の選挙は0（境界値）", thoroughbred.electionBonus(3) == 0);

        expect("タレント出身：メディア2倍（出目5で権力+8）",
                landNew(new MediaSquare(), true, talent, 5).getPower() == P0 + 8);

        KariPlayer pSelf = new KariPlayer("段田", false, selfMade);
        expect("叩き上げ：初期資金-5、当選ボーナス+3",
                pSelf.getFunds() == F0 - 5 && selfMade.winPowerBonus() == 3);
    }

    /** 役職7種の当選回数・与野党・1位/2位・落選の境界値を確認する。 */
    static void checkPosts() {
        Post pm = new PrimeMinisterPost();
        Post sec = new SecretaryGeneralPost();
        Post min = new MinisterPost();
        Post opp = new OppositionLeaderPost();
        Post chair = new CommitteeChairPost();
        Post rank = new RankAndFilePost();
        Post ronin = new RoninPost();

        List<Post> posts = Arrays.asList(pm, sec, min, opp, chair, rank, ronin);
        expect("役職は7種類", posts.size() == 7);

        // 総理大臣（当選6回以上・与党・与党1位・当選）
        expect("総理大臣：当選6回・与党1位なら可", pm.isEligible(6, true, true, true));
        expect("総理大臣：当選5回は不可（境界値）", !pm.isEligible(5, true, true, true));
        expect("総理大臣：与党2位は不可", !pm.isEligible(6, true, true, false));
        expect("総理大臣：野党1位は不可", !pm.isEligible(6, true, false, true));
        expect("総理大臣：落選は不可", !pm.isEligible(6, false, true, true));

        // 幹事長（5回以上・与党）・大臣（4回以上・与党）
        expect("幹事長：当選5回・与党なら可", sec.isEligible(5, true, true, false));
        expect("幹事長：当選4回は不可（境界値）", !sec.isEligible(4, true, true, false));
        expect("大臣：当選4回・与党なら可", min.isEligible(4, true, true, false));
        expect("大臣：当選3回は不可（境界値）", !min.isEligible(3, true, true, false));
        expect("大臣：野党は不可", !min.isEligible(4, true, false, false));

        // 野党党首（4回以上・野党1位）
        expect("野党党首：当選4回・野党1位なら可", opp.isEligible(4, true, false, true));
        expect("野党党首：当選3回は不可（境界値）", !opp.isEligible(3, true, false, true));
        expect("野党党首：与党1位は不可", !opp.isEligible(4, true, true, true));

        // 委員長（2回以上）・ヒラ議員（当選）・浪人（落選）
        expect("委員長：当選2回なら可", chair.isEligible(2, true, false, false));
        expect("委員長：当選1回は不可（境界値）", !chair.isEligible(1, true, true, false));
        expect("ヒラ議員：当選1回なら可・落選は不可", rank.isEligible(1, true, false, false) && !rank.isEligible(5, false, true, true));
        expect("浪人：落選なら可・当選は不可", ronin.isEligible(0, false, true, false) && !ronin.isEligible(0, true, true, false));
    }

    /** カード9種の成功例と、浪人・与野党・役職・当選回数ごとの使用不可境界値を確認する。 */
    static void checkCards() {
        List<Card> catalog = Arrays.asList(
                new OrganizedVotesCard(), new ForcedVoteCard(), new WeeklyScoopCard(),
                new SupportSpeechCard(), new BudgetCard(), new SlushTemptationCard(),
                new DissolutionCard(), new NoConfidenceCard(), new PoachCard());
        expect("カードは9種類", catalog.size() == 9);

        KariPlayer ruling = new KariPlayer("与党A", true, null);
        KariPlayer rulingAlly = new KariPlayer("与党B", true, null);
        KariPlayer opposition = new KariPlayer("野党C", false, null);
        KariPlayer top = new KariPlayer("与党D", true, null);
        top.setTopPower(true);

        // 1〜6：既存6カード
        Card votes = new OrganizedVotesCard();
        play(votes, opposition, null);
        expect("組織票：当選判定+3", opposition.getElectionBonus() == 3 && opposition.getPower() == P0);

        Card forced = new ForcedVoteCard();
        opposition.addCard(forced);
        expectRejectedFromHand("強行採決（野党）", opposition, 0, null);
        play(forced, ruling, null);
        expect("強行採決：与党は権力+10、当選判定-2", ruling.getPower() == P0 + 10 && ruling.getElectionBonus() == -2);

        Card scoop = new WeeklyScoopCard();
        expect("週刊誌スクープ：自分には使えない", !scoop.canUse(ruling, ruling));
        play(scoop, opposition, top);
        expect("週刊誌スクープ：権力1位に-15", top.getPower() == P0 - 15);

        Card support = new SupportSpeechCard();
        ruling.addCard(support);
        expectRejectedFromHand("応援演説（別党）", ruling, 0, opposition);
        ruling.playFromHand(0, rulingAlly);
        expect("応援演説：相手選挙+2、自分資金+5", rulingAlly.getElectionBonus() == 2 && ruling.getFunds() == F0 + 5);

        Card budget = new BudgetCard();
        KariPlayer minister = new KariPlayer("大臣E", true, null);
        minister.addCard(budget);
        expectRejectedFromHand("予算配分（ヒラ議員）", minister, 0, null);
        minister.setPost(new MinisterPost());
        minister.setFunds(9);
        expectRejectedFromHand("予算配分（資金9）", minister, 0, null);
        minister.setFunds(10);
        minister.playFromHand(0, null);
        expect("予算配分：資金10（境界値）で可、資金0・権力+15",
                minister.getFunds() == 0 && minister.getPower() == P0 + 15);

        Card slush = new SlushTemptationCard();
        KariPlayer tempted = new KariPlayer("議員F", false, null);
        tempted.addCard(slush);
        tempted.playFromHand(0, null);
        expect("裏金の誘惑：資金+20、裏金疑惑1個",
                tempted.getFunds() == F0 + 20 && tempted.getSuspicions().size() == 1);

        // 7. 解散（総理のみ可）
        Card dissolution = new DissolutionCard();
        KariPlayer pmPlayer = new KariPlayer("総理G", true, null);
        pmPlayer.setPost(new MinisterPost());
        pmPlayer.addCard(dissolution);
        expectRejectedFromHand("解散（大臣は不可）", pmPlayer, 0, null);
        pmPlayer.setPost(new PrimeMinisterPost());
        expect("解散：総理大臣なら使える", dissolution.canUse(pmPlayer, null));
        pmPlayer.playFromHand(0, null);
        expect("解散：使用後に手札から消費される", pmPlayer.getHand().isEmpty());

        // 8. 内閣不信任決議案（野党のみ可）
        Card noConf = new NoConfidenceCard();
        ruling.addCard(noConf);
        expectRejectedFromHand("内閣不信任決議案（与党は不可）", ruling, 0, pmPlayer);
        opposition.addCard(noConf);
        int pmPowerBefore = pmPlayer.getPower();
        opposition.playFromHand(1, pmPlayer);
        expect("内閣不信任決議案：野党は使え、相手の権力-20", pmPlayer.getPower() == pmPowerBefore - 20);

        // 9. 引き抜き（当選3回以上：2回は不可、3回は可の境界値）
        Card poach = new PoachCard();
        KariPlayer veteran = new KariPlayer("ベテランH", true, null);
        veteran.setWins(2);
        veteran.addCard(poach);
        expectRejectedFromHand("引き抜き（当選2回は不可・境界値）", veteran, 0, rulingAlly);
        veteran.setWins(3);
        int allyPowerBefore = rulingAlly.getPower();
        veteran.playFromHand(0, rulingAlly);
        expect("引き抜き：当選3回で可、自分権力+5・相手権力-5",
                veteran.getPower() == P0 + 5 && rulingAlly.getPower() == allyPowerBefore - 5);

        // 10. 浪人中の使用制限（国会・党内は不可、選挙・スキャンダル・メディアの一部は可）
        KariPlayer roninPlayer = new KariPlayer("浪人I", true, null);
        roninPlayer.setPost(new RoninPost());
        roninPlayer.setWins(6);
        roninPlayer.addCard(forced);
        roninPlayer.addCard(poach);
        roninPlayer.addCard(budget);
        expectRejectedFromHand("浪人中は強行採決を使えない", roninPlayer, 0, null);
        expectRejectedFromHand("浪人中は引き抜きを使えない", roninPlayer, 1, rulingAlly);
        expectRejectedFromHand("浪人中は予算配分を使えない", roninPlayer, 2, null);
        expect("浪人中でも組織票は使える", votes.canUse(roninPlayer, null));
        expect("浪人中でも週刊誌スクープは使える", scoop.canUse(roninPlayer, rulingAlly));
    }

    /** 各カード・出自・役職の説明文に、実際の効果数値・条件が正しく含まれているか照合する。 */
    static void checkDescriptionsMatchEffects() {
        expect("演説マス相当：組織票の説明に+3がある",
                new OrganizedVotesCard().getDescription().contains("+" + OrganizedVotesCard.ELECTION_BONUS));
        expect("強行採決の説明に+10と-2がある",
                new ForcedVoteCard().getDescription().contains("+" + ForcedVoteCard.POWER)
                        && new ForcedVoteCard().getDescription().contains(String.valueOf(ForcedVoteCard.ELECTION_PENALTY)));
        expect("週刊誌スクープの説明に-10と-15がある",
                new WeeklyScoopCard().getDescription().contains(String.valueOf(WeeklyScoopCard.POWER))
                        && new WeeklyScoopCard().getDescription().contains(String.valueOf(WeeklyScoopCard.TOP_POWER)));
        expect("応援演説の説明に+2と+5がある",
                new SupportSpeechCard().getDescription().contains("+" + SupportSpeechCard.TARGET_ELECTION_BONUS)
                        && new SupportSpeechCard().getDescription().contains("+" + SupportSpeechCard.REWARD_FUNDS));
        expect("予算配分の説明に-10と+15がある",
                new BudgetCard().getDescription().contains("-" + BudgetCard.COST_FUNDS)
                        && new BudgetCard().getDescription().contains("+" + BudgetCard.POWER_GAIN));
        expect("裏金の誘惑の説明に+20がある",
                new SlushTemptationCard().getDescription().contains("+" + SlushTemptationCard.FUNDS_GAIN));
        expect("引き抜きの説明に3回と5がある",
                new PoachCard().getDescription().contains(PoachCard.REQUIRED_WINS + "回")
                        && new PoachCard().getDescription().contains(String.valueOf(PoachCard.TRANSFER_POWER)));

        Post pm = new PrimeMinisterPost();
        expect("総理大臣の説明に当選回数と権力が一致",
                pm.getDescription().contains(pm.getRequiredWins() + "回")
                        && pm.getDescription().contains("+" + pm.powerPerTerm()));
        Background tb = new ThoroughbredBackground();
        expect("サラブレッドの説明に選挙ボーナス数値が一致",
                tb.getDescription().contains("+" + tb.electionBonus(1)));
    }

    static void checkTrivia(String path) {
        Map<String, String> trivia = TriviaFile.load(path);
        String[] ids = {"speech", "supporters", "committee", "plenary", "media",
                "organized_votes", "forced_vote", "weekly_scoop",
                "support_speech", "budget", "slush_temptation", "slush_suspicion",
                "dissolution", "no_confidence", "poach",
                "activist", "bureaucrat", "faction_boss", "thoroughbred", "talent", "self_made",
                "post_prime_minister"};
        int found = 0;
        for (String id : ids) {
            if (trivia.containsKey(id)) {
                found++;
            } else {
                System.out.println("  まめちしきがない: " + id);
            }
        }
        expect("まめちしき22件がそろっている", found == ids.length);
        expect("読めないファイルでも止まらない（空の表）", TriviaFile.load("no-such-file.txt").isEmpty());
    }

    // ---- 補助 ----

    static void expectRejectedFromHand(String label, KariPlayer user, int index, KariPlayer target) {
        String before = user.status();
        int handBefore = user.getHand().size();
        int fundsBefore = user.getFunds();
        boolean rejected = false;
        try {
            user.playFromHand(index, target);
        } catch (IllegalStateException e) {
            rejected = true;
        }
        expect(label + "：拒否し手札・資金・権力不変",
                rejected && user.getHand().size() == handBefore
                        && user.getFunds() == fundsBefore
                        && before.equals(user.status()));
    }

    static KariPlayer landNew(Square s, boolean ruling, Background bg, int roll) {
        KariPlayer p = new KariPlayer(bg == null ? "議員" : bg.getName(), ruling, bg);
        land(s, p, roll);
        return p;
    }

    static void land(Square s, KariPlayer p, int roll) {
        String before = p.status();
        Effect e = s.onLanded(p, roll);
        p.apply(e);
        System.out.printf("[%s 出目%d] %s → %s ／ %s%n", s.getName(), roll, before, p.status(), e);
    }

    static void play(Card c, KariPlayer user, KariPlayer target) {
        Effect e = c.play(user, target);
        KariPlayer receiver = e.isToTarget() ? target : user;
        String before = receiver.status();
        if (e.isToTarget()) {
            receiver.applyAsTarget(e);
        } else {
            receiver.apply(e);
        }
        System.out.printf("[%s] %s：%s → %s ／ %s%n", c.getName(), receiver.getName(), before, receiver.status(), e);
    }

    static void expect(String what, boolean ok) {
        System.out.println((ok ? "  ✔ " : "  ✘ ") + what);
        if (!ok) {
            failures++;
        }
    }
}
