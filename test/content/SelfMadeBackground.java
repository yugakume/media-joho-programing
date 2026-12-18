// 担当：金子
package content;

/** 出自「叩き上げ」（R）。開始時の資金−5【仮】、当選するたびに権力+3【仮】。 */
public final class SelfMadeBackground extends Background {
    /** 【仮】開始時の資金減少。 */
    public static final int INITIAL_FUNDS_DELTA = -5;
    /** 【仮】当選ごとの権力ボーナス。 */
    public static final int WIN_POWER_BONUS = 3;

    public SelfMadeBackground() {
        super("self_made", "叩き上げ", "段田 昇");
    }

    @Override
    public int initialFundsDelta() { return INITIAL_FUNDS_DELTA; }

    @Override
    public int winPowerBonus() { return WIN_POWER_BONUS; }

    @Override
    public String getDescription() {
        return "開始時の資金" + INITIAL_FUNDS_DELTA + "、当選するたびに権力+" + WIN_POWER_BONUS;
    }
}
