// 担当：金子
package content;

/** 役職「野党党首」。当選4回以上（野党内権力1位）、権力+15、「内閣不信任決議案」の成功率が上がる。 */
public final class OppositionLeaderPost extends Post {
    public OppositionLeaderPost() {
        super("opposition_leader", "野党党首", 4, 15);
    }

    @Override
    public boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty) {
        return elected && !ruling && topInParty && wins >= getRequiredWins();
    }

    @Override
    public String getAbilityDescription() {
        return "「内閣不信任決議案」の成功率が上がる";
    }
}
