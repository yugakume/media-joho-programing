// 担当：金子
package content;

/** 役職「委員長」。当選2回以上、権力+6。 */
public final class CommitteeChairPost extends Post {
    public CommitteeChairPost() {
        super("committee_chair", "委員長", 2, 6);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return elected && wins >= getRequiredWins();
    }
}
