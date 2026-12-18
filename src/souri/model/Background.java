// 担当：金子（test/content の設計を 2026-12-18 の合意どおり src へ移設。移設：久米。金子の確認待ち）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * 出自（生まれガチャ）の共通の型。マスの効果に倍率をかける。
 * 合意（2026-12-18）：倍率が1未満の「不利な補正」は、プラスの効果にだけかける。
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

    /** 出自の ID。 */
    public String getId() { return id; }
    /** 出自の名前（例：市民活動家）。 */
    public String getName() { return name; }
    /** 架空のキャラクター名。 */
    public String getCharacter() { return character; }

    /** マスごとの倍率。2.0 なら2倍、0.5 なら半分。標準は1倍。 */
    protected double multiplierFor(String squareId) {
        return 1.0;
    }

    /** マスの効果に倍率をかけて返す。端数は切り捨て。不利な倍率はマイナスにかけない。 */
    public final Effect adjust(String squareId, Effect base) {
        double m = multiplierFor(squareId);
        if (m == 1.0) {
            return base;
        }
        return base.withDeltas(scale(base.getPowerDelta(), m), scale(base.getFundsDelta(), m));
    }

    private static int scale(int value, double m) {
        if (m < 1.0 && value < 0) {
            return value;
        }
        return (int) (value * m);
    }
}
