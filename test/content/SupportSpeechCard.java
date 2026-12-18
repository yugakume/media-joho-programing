// 担当：金子
package content;

/**
 * 応援演説カード（選挙系）。同じ党の相手1人を指定して使う。
 * 相手の次の総選挙の当選判定 +2、見返りに自分の資金 +5【仮】。
 */
public final class SupportSpeechCard extends Card {
    public static final int TARGET_ELECTION_BONUS = 2;
    /** 【仮】見返りにもらう資金（要件定義書 7.4 に数値がないため提案）。 */
    public static final int REWARD_FUNDS = 5;

    public SupportSpeechCard() {
        super("support_speech", "応援演説", true);
    }

    @Override
    protected boolean isUsableWhenRonin() { return true; }

    @Override
    public String getDescription() {
        return "同じ党の相手の選挙判定+" + TARGET_ELECTION_BONUS + "、自分の資金+" + REWARD_FUNDS;
    }

    @Override
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return user.isRuling() == target.isRuling();
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return new Effect(getId(),
                user.getName() + "が" + target.getName() + "の応援演説をした",
                true,
                0, REWARD_FUNDS, 0,
                0, 0, TARGET_ELECTION_BONUS,
                null);
    }
}
