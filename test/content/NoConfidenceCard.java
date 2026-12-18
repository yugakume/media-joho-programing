// 担当：金子
package content;

/**
 * 内閣不信任決議案カード（国会系）。野党議員のみ使える（与党・浪人は不可）。
 * 【仮】成功時：相手（総理想定）の権力−20（判定の出目は GameModel 側と合意するまで成功時効果を確認）。
 */
public final class NoConfidenceCard extends Card {
    public static final int TARGET_POWER_PENALTY = -20;

    public NoConfidenceCard() {
        super("no_confidence", "内閣不信任決議案", true);
    }

    @Override
    public String getDescription() {
        return "野党のみ：成功すると総理の権力" + TARGET_POWER_PENALTY;
    }

    @Override
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return !user.isRuling();
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return new Effect(getId(),
                user.getName() + "が内閣不信任決議案を提出した",
                true,
                0, 0, 0,
                TARGET_POWER_PENALTY, 0, 0,
                null);
    }
}
