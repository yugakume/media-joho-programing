// 担当：金子
package content;

/** 役職「党の幹事長」。当選5回以上、権力+15、同じ党の議員の選挙を有利にできる。 */
public final class SecretaryGeneralPost extends Post {
    public SecretaryGeneralPost() {
        super("secretary_general", "党の幹事長", 5, 15);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return elected && ruling && wins >= getRequiredWins();
    }

    @Override
    public boolean isMinisterOrAbove() { return true; }

    @Override
    public String getAbilityDescription() {
        return "同じ党の議員の選挙を有利にできる（幹事長は党の要職）";
    }
}
