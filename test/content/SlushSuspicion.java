// 担当：金子
package content;

/**
 * 裏金疑惑マーク（「裏金の誘惑」で付与）。
 * 毎期末 1/6（出目1）、汚職捜査 1/2（出目1〜3）で発覚し、資金全額没収・権力−30。
 */
public final class SlushSuspicion extends Suspicion {
    public static final int POWER_PENALTY = -30;

    public SlushSuspicion() {
        super("slush_suspicion", "裏金疑惑");
    }

    @Override
    public boolean isExposedAtTermEnd(int roll) {
        return roll == 1;
    }

    @Override
    public boolean isExposedByInvestigation(int roll) {
        return roll <= 3;
    }

    @Override
    public int getPowerPenalty() {
        return POWER_PENALTY;
    }

    @Override
    public boolean confiscatesAllFunds() {
        return true;
    }

    @Override
    public boolean causesImmediateRonin() {
        return false;
    }
}
