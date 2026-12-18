// 担当：金子（test/content の設計（PR #9 時点）を 2026-12-18 の合意どおり src へ移設。移設：久米。金子の確認待ち）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * 疑惑マークの共通の型（抽象クラス）。裏金・賄賂などの疑惑をポリモーフィズムで扱う。
 * 発覚の判定と発覚時の罰は子クラスが決め、罰の反映は GameModel が行う。
 */
public abstract class Suspicion {
    private final String id;
    private final String name;

    protected Suspicion(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** 疑惑マークの ID。 */
    public String getId() { return id; }
    /** 画面に出すマーク名。 */
    public String getName() { return name; }

    /** 毎期末のサイコロ判定で発覚するか（例：出目1で発覚）。 */
    public abstract boolean isExposedAtTermEnd(int roll);
    /** 汚職捜査カードを受けたときのサイコロ判定で発覚するか。 */
    public abstract boolean isExposedByInvestigation(int roll);
    /** 発覚時の権力ペナルティ（負の値）。 */
    public abstract int getPowerPenalty();
    /** 発覚時に資金を全額没収するか。 */
    public abstract boolean confiscatesAllFunds();
    /** 発覚時に即浪人になるか。 */
    public abstract boolean causesImmediateRonin();
}
