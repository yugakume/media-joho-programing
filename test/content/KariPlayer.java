// 担当：金子
package content;

/**
 * 【仮】久米の Politician の代わりに、効果の確認だけに使うテスト専用の議員。
 * 提出用のモデルには入れない。共有型が合意できたら Politician に置き換える。
 */
public final class KariPlayer {
    /** 【仮】初期の権力。要件にないため久米へ提案する。 */
    public static final int INITIAL_POWER = 10;
    /** 【仮】初期の資金。要件にないため久米へ提案する。 */
    public static final int INITIAL_FUNDS = 20;

    private final String name;
    private final boolean ruling;
    private final Background background;
    private int power = INITIAL_POWER;
    private int funds = INITIAL_FUNDS;
    private int electionBonus;
    private boolean topPower;

    /** 名前・与党かどうか・出自を指定して作る。出自がなければ null。 */
    public KariPlayer(String name, boolean ruling, Background background) {
        this.name = name;
        this.ruling = ruling;
        this.background = background;
    }

    /** 効果を反映する（本番では GameModel が行う処理の代わり）。 */
    public void apply(Effect e) {
        power += e.getPowerDelta();
        funds += e.getFundsDelta();
        electionBonus += e.getElectionBonusDelta();
    }

    public String getName() { return name; }
    public boolean isRuling() { return ruling; }
    public Background getBackground() { return background; }
    public int getPower() { return power; }
    public int getFunds() { return funds; }
    public int getElectionBonus() { return electionBonus; }
    /** 4人の中で権力1位か（本番では GameModel が判定する）。 */
    public boolean isTopPower() { return topPower; }
    public void setTopPower(boolean topPower) { this.topPower = topPower; }

    /** 確認ログ用の状態。 */
    public String status() {
        return String.format("権力%d 資金%d 選挙%+d", power, funds, electionBonus);
    }
}
