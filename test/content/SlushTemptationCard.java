// 担当：金子
package content;

/**
 * 裏金の誘惑カード（スキャンダル系）。誰でも使える。
 * すぐに資金 +20 を得るが、「裏金疑惑」マーク（SlushSuspicion）がつく。
 */
public final class SlushTemptationCard extends Card {
    public static final int FUNDS_GAIN = 20;

    public SlushTemptationCard() {
        super("slush_temptation", "裏金の誘惑", false);
    }

    @Override
    protected boolean isUsableWhenRonin() { return true; }

    @Override
    public String getDescription() {
        return "資金+" + FUNDS_GAIN + "、裏金疑惑マークがつく";
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return new Effect(getId(),
                user.getName() + "が裏金の誘惑に負けた（裏金疑惑がついた）",
                false,
                0, FUNDS_GAIN, 0,
                0, 0, 0,
                new SlushSuspicion());
    }
}
