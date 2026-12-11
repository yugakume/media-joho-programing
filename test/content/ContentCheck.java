// 担当：金子
package content;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * マス5種・カード6種・出自2種・役職7種の効果を GUI なしで確認する main。
 * 共通の型（Square / Card / Background / Post）から呼び、変更前後の値を表示する。失敗すると終了コード1。
 * 使い方：java -cp <出力先> content.ContentCheck [まめちしきファイルのパス]
 */
public final class ContentCheck {
    private static final int P0 = KariPlayer.INITIAL_POWER;
    private static final int F0 = KariPlayer.INITIAL_FUNDS;
    private static int failures;

    public static void main(String[] args) {
        System.out.println("== マス（共通の型 Square から呼ぶ）==");
        checkSpeech();
        checkSquares();
        System.out.println("== 出自（Background の倍率）==");
        checkBackgrounds();
        System.out.println("== 役職データ（共通の型 Post 7種）==");
        checkPosts();
        System.out.println("== カード（共通の型 Card 6種：成功と使用不可）==");
        checkCards();
        System.out.println("== まめちしき（データファイル）==");
        checkTrivia(args.length > 0 ? args[0] : "resources/souri/data/trivia.txt");
        if (failures > 0) {
            System.out.println("NG: " + failures + "件");
            System.exit(1);
        }
        System.out.println("OK");
    }

    /** 演説マスを共通の型 Square から呼び、権力が3増えることを確認する。 */
    static void checkSpeech() {
        KariPlayer p = new KariPlayer("議員A", true, null);
        land(new SpeechSquare(), p, 1);
        expect("演説で権力+3", p.getPower() == P0 + 3);
        expect("演説で資金は変わらない", p.getFunds() == F0);
    }

    /** 残りの4マスを、同じ Square 型の配列からまとめて呼べることを確認する。 */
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

    /** 出自2種の倍率が、該当するマスだけにかかることを確認する。 */
    static void checkBackgrounds() {
        Background activist = new ActivistBackground();
        Background bureaucrat = new BureaucratBackground();
        System.out.println("出自: " + activist.getName() + "（" + activist.getCharacter() + "）、"
                + bureaucrat.getName() + "（" + bureaucrat.getCharacter() + "）");

        expect("市民活動家：演説2倍で権力+6", landNew(new SpeechSquare(), true, activist, 1).getPower() == P0 + 6);
        expect("市民活動家：支援者半分で資金+2（切り捨て）",
                landNew(new SupportersSquare(), true, activist, 1).getFunds() == F0 + 2);
        expect("市民活動家：委員会は通常（出目4で+4）",
                landNew(new CommitteeSquare(), true, activist, 4).getPower() == P0 + 4);

        expect("官僚出身：委員会2倍（出目4で+8）",
                landNew(new CommitteeSquare(), true, bureaucrat, 4).getPower() == P0 + 8);
        expect("官僚出身：メディア半分（+4→+2）",
                landNew(new MediaSquare(), true, bureaucrat, 5).getPower() == P0 + 2);
        expect("官僚出身：メディア半分（-2→-1）",
                landNew(new MediaSquare(), true, bureaucrat, 2).getPower() == P0 - 1);
        expect("官僚出身：演説は通常（+3）", landNew(new SpeechSquare(), true, bureaucrat, 1).getPower() == P0 + 3);
    }

    /** 役職7種のデータ（当選回数・1期あたり権力・条件判定）を確認する。 */
    static void checkPosts() {
        List<Post> posts = Arrays.asList(
                new PrimeMinisterPost(), new SecretaryGeneralPost(), new MinisterPost(),
                new OppositionLeaderPost(), new CommitteeChairPost(), new RankAndFilePost(),
                new RoninPost());
        expect("役職は7種類", posts.size() == 7);
        for (Post post : posts) {
            System.out.printf("  %s（必要当選%d回、権力+%d、大臣以上=%s、能力=%s）%n",
                    post.getName(), post.getRequiredWins(), post.powerPerTerm(),
                    post.isMinisterOrAbove(), post.getAbilityDescription());
        }
        expect("総理大臣：当選6回・権力+30・総理かつ大臣以上",
                posts.get(0).getRequiredWins() == 6 && posts.get(0).powerPerTerm() == 30
                        && posts.get(0).isPrimeMinister() && posts.get(0).isMinisterOrAbove());
        expect("大臣：当選4回・権力+12・大臣以上（総理ではない）",
                posts.get(2).getRequiredWins() == 4 && posts.get(2).powerPerTerm() == 12
                        && posts.get(2).isMinisterOrAbove() && !posts.get(2).isPrimeMinister());
        expect("ヒラ議員：権力+2・大臣未満",
                posts.get(5).powerPerTerm() == 2 && !posts.get(5).isMinisterOrAbove());
        expect("浪人：権力+0", posts.get(6).powerPerTerm() == 0);
    }

    /** カード6種の成功例と使用不可の例を確認する。使用不可なら手札・資金・権力は変わらない。 */
    static void checkCards() {
        List<Card> catalog = Arrays.asList(
                new OrganizedVotesCard(), new ForcedVoteCard(), new WeeklyScoopCard(),
                new SupportSpeechCard(), new BudgetCard(), new SlushTemptationCard());
        expect("カードは6種類", catalog.size() == 6);

        KariPlayer ruling = new KariPlayer("与党A", true, null);
        KariPlayer rulingAlly = new KariPlayer("与党B", true, null);
        KariPlayer opposition = new KariPlayer("野党C", false, null);
        KariPlayer top = new KariPlayer("与党D", true, null);
        top.setTopPower(true);

        // 1. 組織票
        Card votes = new OrganizedVotesCard();
        expect("組織票：野党でも使える", votes.canUse(opposition, null));
        play(votes, opposition, null);
        expect("組織票：当選判定+3", opposition.getElectionBonus() == 3 && opposition.getPower() == P0);

        // 2. 強行採決（手札経由で使用不可時に手札・資金が変わらないことも確認）
        Card forced = new ForcedVoteCard();
        opposition.addCard(forced);
        expect("強行採決：野党は使えない", !forced.canUse(opposition, null));
        expectRejectedFromHand("強行採決（野党）", opposition, 0, null);
        play(forced, ruling, null);
        expect("強行採決：与党は権力+10、当選判定-2", ruling.getPower() == P0 + 10 && ruling.getElectionBonus() == -2);

        // 3. 週刊誌スクープ
        Card scoop = new WeeklyScoopCard();
        expect("週刊誌スクープ：相手がいないと使えない", !scoop.canUse(ruling, null));
        expect("週刊誌スクープ：自分には使えない", !scoop.canUse(ruling, ruling));
        play(scoop, opposition, ruling);
        expect("週刊誌スクープ：相手の権力-10", ruling.getPower() == P0 + 10 - 10);
        play(scoop, opposition, top);
        expect("週刊誌スクープ：相手が権力1位なら-15", top.getPower() == P0 - 15);
        expect("週刊誌スクープ：使った人は変わらない", opposition.getPower() == P0);

        // 4. 応援演説（同じ党の相手のみ可、相手選挙+2・自分資金+5）
        Card support = new SupportSpeechCard();
        ruling.addCard(support);
        expect("応援演説：別の党（野党）には使えない", !support.canUse(ruling, opposition));
        expectRejectedFromHand("応援演説（別党）", ruling, 0, opposition);
        expect("応援演説：同じ党の相手には使える", support.canUse(ruling, rulingAlly));
        int fundsBeforeSupport = ruling.getFunds();
        int allyBonusBefore = rulingAlly.getElectionBonus();
        Effect se = ruling.playFromHand(0, rulingAlly);
        System.out.printf("[応援演説] %s → %s ／ %s%n", ruling.getName(), ruling.status(), se);
        expect("応援演説：相手の当選判定+2、自分の資金+5、手札-1",
                rulingAlly.getElectionBonus() == allyBonusBefore + 2
                        && ruling.getFunds() == fundsBeforeSupport + 5
                        && ruling.getHand().isEmpty());

        // 5. 予算配分（大臣以上＆資金10以上のみ可）
        Card budget = new BudgetCard();
        KariPlayer minister = new KariPlayer("大臣E", true, null);
        minister.addCard(budget);
        expect("予算配分：ヒラ議員は使えない", !budget.canUse(minister, null));
        expectRejectedFromHand("予算配分（ヒラ議員）", minister, 0, null);

        minister.setPost(new MinisterPost());
        minister.setFunds(9);
        expect("予算配分：大臣でも資金9では使えない", !budget.canUse(minister, null));
        expectRejectedFromHand("予算配分（資金不足）", minister, 0, null);

        minister.setFunds(F0);
        expect("予算配分：大臣かつ資金20なら使える", budget.canUse(minister, null));
        Effect be = minister.playFromHand(0, null);
        System.out.printf("[予算配分] %s → %s ／ %s%n", minister.getName(), minister.status(), be);
        expect("予算配分：資金-10、権力+15、手札-1",
                minister.getFunds() == F0 - 10 && minister.getPower() == P0 + 15
                        && minister.getHand().isEmpty());

        // 6. 裏金の誘惑（資金+20、裏金疑惑マーク付与）
        Card slush = new SlushTemptationCard();
        KariPlayer tempted = new KariPlayer("議員F", false, null);
        tempted.addCard(slush);
        expect("裏金の誘惑：誰でも使える", slush.canUse(tempted, null));
        Effect te = tempted.playFromHand(0, null);
        System.out.printf("[裏金の誘惑] %s → %s ／ %s%n", tempted.getName(), tempted.status(), te);
        expect("裏金の誘惑：資金+20、裏金疑惑マーク1個付与",
                tempted.getFunds() == F0 + 20
                        && tempted.getSuspicions().size() == 1
                        && tempted.getSuspicions().get(0) instanceof SlushSuspicion);
        Suspicion mark = tempted.getSuspicions().get(0);
        expect("裏金疑惑：期末は1で発覚・2はセーフ",
                mark.isExposedAtTermEnd(1) && !mark.isExposedAtTermEnd(2));
        expect("裏金疑惑：汚職捜査は3で発覚・4はセーフ",
                mark.isExposedByInvestigation(3) && !mark.isExposedByInvestigation(4));
    }

    /** まめちしきファイルに、今回のマス・カード・出自・役職のIDがすべてあるか確認する。 */
    static void checkTrivia(String path) {
        Map<String, String> trivia = TriviaFile.load(path);
        String[] ids = {"speech", "supporters", "committee", "plenary", "media",
                "organized_votes", "forced_vote", "weekly_scoop",
                "support_speech", "budget", "slush_temptation", "slush_suspicion",
                "activist", "bureaucrat", "post_prime_minister"};
        int found = 0;
        for (String id : ids) {
            if (trivia.containsKey(id)) {
                found++;
            } else {
                System.out.println("  まめちしきがない: " + id);
            }
        }
        System.out.println("例）" + trivia.get("speech"));
        expect("まめちしき15件がそろっている", found == ids.length);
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
        expect(label + "：使用不可で拒否し、手札・資金・権力は変わらない",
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
