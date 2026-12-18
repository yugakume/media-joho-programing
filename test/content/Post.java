// 担当：金子
package content;

/**
 * 役職の共通の型（抽象クラス）。必要な当選回数・1期あたりの権力・使えるカードの条件を持つ。
 * 役職の決定処理（誰がどの役職に就くか）は久米の担当。データと条件判定を金子が提供する。
 */
public abstract class Post {
    private final String id;
    private final String name;
    private final int requiredWins;
    private final int powerPerTerm;

    protected Post(String id, String name, int requiredWins, int powerPerTerm) {
        this.id = id;
        this.name = name;
        this.requiredWins = requiredWins;
        this.powerPerTerm = powerPerTerm;
    }

    /** 役職ID。 */
    public String getId() { return id; }
    /** 画面に出す役職名。 */
    public String getName() { return name; }
    /** 就任に必要な当選回数（0は条件なし）。 */
    public int getRequiredWins() { return requiredWins; }
    /** 1期あたりに加算される権力ポイント。 */
    public int powerPerTerm() { return powerPerTerm; }

    /**
     * 期末の役職決定で、この役職の条件を満たすか判定する（久米の期末処理から呼ぶ想定）。
     * @param wins 当選回数
     * @param elected 今回の総選挙に当選したか（false なら浪人）
     * @param ruling 与党かどうか
     * @param topInParty 所属党の中で権力1位かどうか
     */
    public abstract boolean isEligible(int wins, boolean elected, boolean ruling, boolean topInParty);

    /** 浪人状態か（議員でないため一部カードが使えない判定に使う）。 */
    public boolean isRonin() { return false; }
    /** 大臣以上の役職か（「予算配分」「天下りのあっせん」の使用条件に使う）。 */
    public boolean isMinisterOrAbove() { return false; }
    /** 総理大臣か（「解散」の使用条件に使う）。 */
    public boolean isPrimeMinister() { return false; }
    /** 特殊能力の説明文。 */
    public String getAbilityDescription() { return "なし"; }
    /** 条件と権力を含む説明文（照合チェック用）。 */
    public String getDescription() {
        return String.format("%s：必要当選%d回、1期権力+%d（%s）",
                name, requiredWins, powerPerTerm, getAbilityDescription());
    }
}
