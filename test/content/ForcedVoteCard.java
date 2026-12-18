// 担当：金子
package content;

/** 強行採決カード。与党のみ。権力+10、次の総選挙の当選判定−2【仮】。 */
public final class ForcedVoteCard extends Card {
    public static final int POWER = 10;
    /** 【仮】「次の選挙で不利」の大きさ。要件に数値がないため久米へ提案する。 */
    public static final int ELECTION_PENALTY = -2;

    public ForcedVoteCard() {
        super("forced_vote", "強行採決", false);
    }

    @Override
    public String getDescription() {
        return "与党のみ：権力+" + POWER + "、次の選挙判定" + ELECTION_PENALTY;
    }

    @Override
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return user.isRuling();
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return new Effect(getId(), user.getName() + "は議論を打ち切って採決した", false, POWER, 0, ELECTION_PENALTY);
    }
}
