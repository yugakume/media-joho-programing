// 担当：金子
package content;

/** マス・カード・出自の効果を GUI なしで確認する main。失敗すると終了コード1。 */
public final class ContentCheck {
    private static int failures;

    public static void main(String[] args) {
        checkSpeech();
        if (failures > 0) {
            System.out.println("NG: " + failures + "件");
            System.exit(1);
        }
        System.out.println("OK");
    }

    /** 演説マスを共通の型 Square から呼び、権力が3増えることを確認する。 */
    static void checkSpeech() {
        KariPlayer p = new KariPlayer("議員A", true, null);
        Square square = new SpeechSquare();
        String before = p.status();
        Effect e = square.onLanded(p, 1);
        p.apply(e);
        log(square.getName(), before, e, p);
        expect("演説で権力+3", p.getPower() == KariPlayer.INITIAL_POWER + 3);
        expect("演説で資金は変わらない", p.getFunds() == KariPlayer.INITIAL_FUNDS);
    }

    static void log(String label, String before, Effect e, KariPlayer p) {
        System.out.printf("[%s] %s → %s ／ %s%n", label, before, p.status(), e);
    }

    static void expect(String what, boolean ok) {
        System.out.println((ok ? "  ✔ " : "  ✘ ") + what);
        if (!ok) {
            failures++;
        }
    }
}
