// 担当：金子
package content;

/**
 * 出自（生まれガチャ）の共通の型。マスの倍率・初期補正・選挙補正・期末補正を持つ。
 * 数値のうち要件にないものは【仮】として久米と合意する。
 */
public abstract class Background {
    private final String id;
    private final String name;
    private final String character;

    protected Background(String id, String name, String character) {
        this.id = id;
        this.name = name;
        this.character = character;
    }

    public String getId() { return id; }
    /** 出自の名前（例：市民活動家）。 */
    public String getName() { return name; }
    /** 架空のキャラクター名。 */
    public String getCharacter() { return character; }
    /** 画面や照合に使う説明文。 */
    public abstract String getDescription();

    /** ゲーム開始時の権力補正（標準0）。 */
    public int initialPowerBonus() { return 0; }
    /** ゲーム開始時の資金補正（標準0）。 */
    public int initialFundsDelta() { return 0; }
    /**
     * 総選挙の当選判定に加える補正。electionNumber は1回目の選挙なら1。
     * 久米の期末総選挙処理から呼ばれる想定。
     */
    public int electionBonus(int electionNumber) { return 0; }
    /** 当選するたびに得られる権力ボーナス（標準0）。 */
    public int winPowerBonus() { return 0; }
    /** 毎期末にかかる維持費（正の値で支出、標準0）。 */
    public int termMaintenanceCost() { return 0; }

    /** マスごとの倍率。2.0 なら2倍、0.5 なら半分。標準は1倍。 */
    protected double multiplierFor(String squareId) {
        return 1.0;
    }

    /** マスの効果に倍率をかけて返す。端数は0に近い方へ切り捨て【仮】。 */
    public final Effect adjust(String squareId, Effect base) {
        double m = multiplierFor(squareId);
        if (m == 1.0) {
            return base;
        }
        return base.withDeltas((int) (base.getPowerDelta() * m), (int) (base.getFundsDelta() * m));
    }
}
