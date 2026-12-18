// 担当：金子（test/content の設計（PR #9 時点）を 2026-12-18 の合意どおり src へ移設。移設：久米。金子の確認待ち）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * マスの共通の型（抽象クラス）。子クラスが止まったときの効果を決める。
 * 出目は GameModel 側の Dice で振って渡す。マスは議員を書き換えず、効果を返す。
 */
public abstract class Square {
    private final String id;
    private final String name;

    protected Square(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** マスの ID（まめちしきのキーにも使う）。 */
    public String getId() { return id; }
    /** 画面に出すマスの名前。 */
    public String getName() { return name; }

    /** 止まったときの効果を返す。出自の倍率をかけたあとの値。議員は書き換えない。 */
    public final Effect onLanded(PoliticianInfo p, int roll) {
        if (roll < 1 || roll > 6) {
            throw new IllegalArgumentException("出目は1〜6: " + roll);
        }
        Effect base = baseEffect(p, roll);
        Background bg = p.getBackground();
        return bg == null ? base : bg.adjust(id, base);
    }

    /** 出自の補正をかける前の、このマス本来の効果。子クラスが実装する。 */
    protected abstract Effect baseEffect(PoliticianInfo p, int roll);
}
