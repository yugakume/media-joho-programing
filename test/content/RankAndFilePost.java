// 担当：金子
package content;

/** 役職「ヒラ議員」。当選1回以上（条件なしの基本役職）、権力+2。 */
public final class RankAndFilePost extends Post {
    public RankAndFilePost() {
        super("rank_and_file", "ヒラ議員", 0, 2);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return elected;
    }
}
