// 担当：金子
package content;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * マス5種・カード3種・出自2種の効果を GUI なしで確認する main。
 * 共通の型（Square / Card / Background）から呼び、変更前後の値を表示する。失敗すると終了コード1。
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
        System.out.println("== カード（共通の型 Card から呼ぶ）==");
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

    /** カード3種の成功例と使用不可の例を確認する。使用不可なら値は変わらない。 */
    static void checkCards() {
        KariPlayer ruling = new KariPlayer("与党A", true, null);
        KariPlayer opposition = new KariPlayer("野党B", false, null);
        KariPlayer top = new KariPlayer("与党C", true, null);
        top.setTopPower(true);

        Card votes = new OrganizedVotesCard();
        expect("組織票：野党でも使える", votes.canUse(opposition, null));
        play(votes, opposition, null);
        expect("組織票：当選判定+3", opposition.getElectionBonus() == 3 && opposition.getPower() == P0);

        Card forced = new ForcedVoteCard();
        expect("強行採決：野党は使えない", !forced.canUse(opposition, null));
        String before = opposition.status();
        boolean rejected = false;
        try {
            forced.play(opposition, null);
        } catch (IllegalStateException e) {
            rejected = true;
        }
        expect("強行採決：野党が使うと拒否し、値は変わらない", rejected && before.equals(opposition.status()));
        play(forced, ruling, null);
        expect("強行採決：与党は権力+10、当選判定-2", ruling.getPower() == P0 + 10 && ruling.getElectionBonus() == -2);

        Card scoop = new WeeklyScoopCard();
        expect("週刊誌スクープ：相手がいないと使えない", !scoop.canUse(ruling, null));
        expect("週刊誌スクープ：自分には使えない", !scoop.canUse(ruling, ruling));
        play(scoop, opposition, ruling);
        expect("週刊誌スクープ：相手の権力-10", ruling.getPower() == P0 + 10 - 10);
        play(scoop, opposition, top);
        expect("週刊誌スクープ：相手が権力1位なら-15", top.getPower() == P0 - 15);
        expect("週刊誌スクープ：使った人は変わらない", opposition.getPower() == P0);
    }

    /** まめちしきファイルに、今回のマス・カード・出自のIDがすべてあるか確認する。 */
    static void checkTrivia(String path) {
        Map<String, String> trivia = TriviaFile.load(path);
        String[] ids = {"speech", "supporters", "committee", "plenary", "media",
                "organized_votes", "forced_vote", "weekly_scoop", "activist", "bureaucrat"};
        int found = 0;
        for (String id : ids) {
            if (trivia.containsKey(id)) {
                found++;
            } else {
                System.out.println("  まめちしきがない: " + id);
            }
        }
        System.out.println("例）" + trivia.get("speech"));
        expect("まめちしき10件がそろっている", found == ids.length);
        expect("読めないファイルでも止まらない（空の表）", TriviaFile.load("no-such-file.txt").isEmpty());
    }

    // ---- 補助 ----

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
        receiver.apply(e);
        System.out.printf("[%s] %s：%s → %s ／ %s%n", c.getName(), receiver.getName(), before, receiver.status(), e);
    }

    static void expect(String what, boolean ok) {
        System.out.println((ok ? "  ✔ " : "  ✘ ") + what);
        if (!ok) {
            failures++;
        }
    }
}
