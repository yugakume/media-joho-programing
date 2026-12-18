// 担当：金子（test/content の設計を 2026-12-18 の合意どおり src へ移設。移設：久米。金子の確認待ち）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * 役職の共通の型（抽象クラス）。必要な当選回数・1期あたりの権力・使えるカードの条件を持つ。
 * 誰がどの役職に就くかの決定は GameModel（久米）、役職データは子クラス（金子）。
 */
public abstract class Post {
    private final String id;
    private final String name;
    private final int requiredWins;
    private final int powerPerTerm;

    protected Post(String id, String name, int requiredWins, int powerPerTerm) {
        this.id = id;
        this.name = name;
        this.requiredWins = requiredWins;
        this.powerPerTerm = powerPerTerm;
    }

    /** 役職 ID。 */
    public String getId() { return id; }
    /** 画面に出す役職名。 */
    public String getName() { return name; }
    /** 就任に必要な当選回数（0 は条件なし）。 */
    public int getRequiredWins() { return requiredWins; }
    /** 1期あたりに加算される権力ポイント。 */
    public int powerPerTerm() { return powerPerTerm; }

    /** 大臣以上の役職か（「予算配分」などの使用条件）。合意：幹事長は false。 */
    public boolean isMinisterOrAbove() { return false; }
    /** 総理大臣か（「解散」の使用条件）。 */
    public boolean isPrimeMinister() { return false; }
    /** 特殊能力の説明文。 */
    public String getAbilityDescription() { return "なし"; }
}
