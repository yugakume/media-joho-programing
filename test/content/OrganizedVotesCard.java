// 担当：金子
package content;

/** 組織票カード。誰でも使え、次の総選挙の当選判定が3上がる。 */
public final class OrganizedVotesCard extends Card {
    public static final int ELECTION_BONUS = 3;

    public OrganizedVotesCard() {
        super("organized_votes", "組織票", false);
    }

    @Override
    protected boolean isUsableWhenRonin() { return true; }

    @Override
    public String getDescription() {
        return "次の総選挙の当選判定+" + ELECTION_BONUS;
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return new Effect(getId(), user.getName() + "は団体の支援をとりつけた", false, 0, 0, ELECTION_BONUS);
    }
}
