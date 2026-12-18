// 担当：金子
package content;

/** 役職「浪人」。落選中の状態、権力+0、「地元回り」で次の選挙が有利になる。 */
public final class RoninPost extends Post {
    public RoninPost() {
        super("ronin", "浪人", 0, 0);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return !elected;
    }

    @Override
    public boolean isRonin() { return true; }

    @Override
    public String getAbilityDescription() {
        return "「地元回り」で次の選挙が有利になる";
    }
}
