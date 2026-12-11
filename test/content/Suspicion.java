// 担当：金子
package content;

/**
 * 疑惑マークの共通の型（抽象クラス）。裏金・賄賂などの疑惑をポリモーフィズムで扱う。
 * 発覚率（出目判定）と発覚時の罰は子クラスが決める。
 */
public abstract class Suspicion {
    private final String id;
    private final String name;

    protected Suspicion(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** 疑惑マークのID。 */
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
