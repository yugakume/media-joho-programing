// 担当：金子
package content;

/** 役職「大臣」。当選4回以上、権力+12、「予算配分」が使える。 */
public final class MinisterPost extends Post {
    public MinisterPost() {
        super("minister", "大臣", 4, 12);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return elected && ruling && wins >= getRequiredWins();
    }

    @Override
    public boolean isMinisterOrAbove() { return true; }

    @Override
    public String getAbilityDescription() {
        return "「予算配分」が使える";
    }
}
