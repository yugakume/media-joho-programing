// 担当：金子
package content;

/**
 * 予算配分カード（国会系）。大臣以上のみ、資金10【仮】を使って権力+15【仮】。
 * 役職が大臣未満、または資金が10未満のときは使用不可（手札・資金は変わらない）。
 */
public final class BudgetCard extends Card {
    /** 【仮】必要な資金（要件に数値がないため久米へ提案）。 */
    public static final int COST_FUNDS = 10;
    /** 【仮】増える権力（要件に数値がないため久米へ提案）。 */
    public static final int POWER_GAIN = 15;

    public BudgetCard() {
        super("budget", "予算配分", false);
    }

    @Override
    public String getDescription() {
        return "大臣以上：資金-" + COST_FUNDS + "で権力+" + POWER_GAIN;
    }

    @Override
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return user.getPost() != null
                && user.getPost().isMinisterOrAbove()
                && user.getFunds() >= COST_FUNDS;
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return Effect.self(getId(), user.getName() + "が予算配分で実績を作った", POWER_GAIN, -COST_FUNDS);
    }
}
