// 担当：金子
package content;

/** 役職「総理大臣」。当選6回以上（与党内権力1位）、権力+30、「解散」が使える。 */
public final class PrimeMinisterPost extends Post {
    public PrimeMinisterPost() {
        super("prime_minister", "総理大臣", 6, 30);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return elected && ruling && topInParty && wins >= getRequiredWins();
    }

    @Override
    public boolean isMinisterOrAbove() { return true; }

    @Override
    public boolean isPrimeMinister() { return true; }

    @Override
    public String getAbilityDescription() {
        return "「解散」と「予算配分」が使える";
    }
}
