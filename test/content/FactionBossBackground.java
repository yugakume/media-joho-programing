// 担当：金子
package content;

/** 出自「派閥領袖」（SSR）。権力+10【仮】で開始、期末に維持費3【仮】がかかる。 */
public final class FactionBossBackground extends Background {
    /** 【仮】初期の権力ボーナス。 */
    public static final int INITIAL_POWER_BONUS = 10;
    /** 【仮】期末にかかる維持費。 */
    public static final int MAINTENANCE_COST = 3;

    public FactionBossBackground() {
        super("faction_boss", "派閥領袖", "大門 権蔵");
    }

    @Override
    public int initialPowerBonus() { return INITIAL_POWER_BONUS; }

    @Override
    public int termMaintenanceCost() { return MAINTENANCE_COST; }

    @Override
    public String getDescription() {
        return "開始時の権力+" + INITIAL_POWER_BONUS + "、期末ごとに維持費" + MAINTENANCE_COST;
    }
}
