// 担当：金子
package content;

/** 出自「サラブレッド（世襲）」（SSR）。最初の2回の総選挙で当選判定+2【仮】。 */
public final class ThoroughbredBackground extends Background {
    /** 【仮】最初の2回の選挙ボーナス。 */
    public static final int EARLY_ELECTION_BONUS = 2;

    public ThoroughbredBackground() {
        super("thoroughbred", "サラブレッド", "二世谷 継彦");
    }

    @Override
    public int electionBonus(int electionNumber) {
        return (electionNumber >= 1 && electionNumber <= 2) ? EARLY_ELECTION_BONUS : 0;
    }

    @Override
    public String getDescription() {
        return "最初の2回の選挙で当選判定+" + EARLY_ELECTION_BONUS;
    }
}
