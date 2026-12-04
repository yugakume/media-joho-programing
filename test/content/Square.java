// 担当：金子
package content;

/**
 * マスの共通の型（抽象クラス）。子クラスが止まったときの効果を決める。
 * 【仮】引数は共有型の合意待ち。出目は GameModel 側の Dice で振って渡してもらう案。
 */
public abstract class Square {
    private final String id;
    private final String name;

    protected Square(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** マスのID（まめちしきのキーにも使う）。 */
    public String getId() { return id; }
    /** 画面に出すマスの名前。 */
    public String getName() { return name; }

    /** 止まったときの効果を返す。出自の倍率をかけたあとの値。議員は書き換えない。 */
    public final Effect onLanded(KariPlayer p, int roll) {
        if (roll < 1 || roll > 6) {
            throw new IllegalArgumentException("出目は1〜6: " + roll);
        }
        Effect base = baseEffect(p, roll);
        Background bg = p.getBackground();
        return bg == null ? base : bg.adjust(id, base);
    }

    /** 出自の補正をかける前の、このマス本来の効果。子クラスが実装する。 */
    protected abstract Effect baseEffect(KariPlayer p, int roll);
}
