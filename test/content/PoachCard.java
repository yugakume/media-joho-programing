// 担当：金子
package content;

/**
 * 引き抜きカード（党内系）。当選3回以上の議員のみ使える（2回以下・浪人は不可）。
 * 相手の権力を5【仮】減らし、自分の権力を5【仮】増やす。
 */
public final class PoachCard extends Card {
    public static final int REQUIRED_WINS = 3;
    /** 【仮】移動する権力量（要件に数値がないため久米へ提案）。 */
    public static final int TRANSFER_POWER = 5;

    public PoachCard() {
        super("poach", "引き抜き", true);
    }

    @Override
    public String getDescription() {
        return "当選" + REQUIRED_WINS + "回以上：相手の権力" + TRANSFER_POWER + "を自分に移す";
    }

    @Override
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return user.getWins() >= REQUIRED_WINS;
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return new Effect(getId(),
                user.getName() + "が" + target.getName() + "の支持者を引き抜いた",
                true,
                TRANSFER_POWER, 0, 0,
                -TRANSFER_POWER, 0, 0,
                null);
    }
}
