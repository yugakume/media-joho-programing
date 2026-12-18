// 担当：金子
package content;

/** 週刊誌スクープカード。相手の権力−10、相手が権力1位なら−15（出る杭は打たれる）。 */
public final class WeeklyScoopCard extends Card {
    public static final int POWER = -10;
    public static final int TOP_POWER = -15;

    public WeeklyScoopCard() {
        super("weekly_scoop", "週刊誌スクープ", true);
    }

    @Override
    protected boolean isUsableWhenRonin() { return true; }

    @Override
    public String getDescription() {
        return "相手の権力" + POWER + "（1位なら" + TOP_POWER + "）";
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        int delta = target.isTopPower() ? TOP_POWER : POWER;
        return new Effect(getId(), target.getName() + "の記事が週刊誌に載った", true, delta, 0, 0);
    }
}
