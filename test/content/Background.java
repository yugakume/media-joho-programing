// 担当：金子
package content;

/**
 * 出自（生まれガチャ）の共通の型。マスの効果に倍率をかける。
 * 初期値・選挙ボーナスは共有型の合意後に追加する。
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
