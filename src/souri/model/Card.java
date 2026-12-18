// 担当：金子（test/content の設計（PR #9 時点）を 2026-12-18 の合意どおり src へ移設。移設：久米。金子の確認待ち）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * カードの共通の型（抽象クラス）。使える条件と効果を子クラスが決める。
 * 使えないとき、GameModel は何も変えずに unavailableReason の文を通知する。
 */
public abstract class Card {
    private final String id;
    private final String name;
    private final boolean needsTarget;

    protected Card(String id, String name, boolean needsTarget) {
        this.id = id;
        this.name = name;
        this.needsTarget = needsTarget;
    }

    /** カードの ID。 */
    public String getId() { return id; }
    /** 表示名（表示モード対応は後で getName(mode) に広げる）。 */
    public String getName() { return name; }
    /** 相手を指定するカードなら true。 */
    public boolean needsTarget() { return needsTarget; }
    /** 画面に出す説明文。 */
    public abstract String getDescription();
    /** 浪人中でも使えるカードなら true（標準は false：議員のみ【仮】）。 */
    protected boolean isUsableWhenRonin() { return false; }

    /** 使えるかどうか。target は対象（不要なら null）。 */
    public final boolean canUse(PoliticianInfo user, PoliticianInfo target) {
        if (user.isRonin() && !isUsableWhenRonin()) {
            return false;
        }
        if (needsTarget && (target == null || target.getIndex() == user.getIndex())) {
            return false;
        }
        return canUseBy(user, target);
    }

    /** 子クラスごとの使用条件。標準は誰でも使える。 */
    protected boolean canUseBy(PoliticianInfo user, PoliticianInfo target) {
        return true;
    }

    /** 使えない理由（画面に出す文）。子クラスで具体的な文に変えてよい。 */
    public String unavailableReason(PoliticianInfo user, PoliticianInfo target) {
        if (user.isRonin() && !isUsableWhenRonin()) {
            return "浪人中は" + name + "を使えません（議員に戻ると使えます）";
        }
        if (needsTarget && (target == null || target.getIndex() == user.getIndex())) {
            return name + "は、自分以外の相手を選んで使うカードです";
        }
        return name + "を使う条件を満たしていません";
    }

    /** 効果を返す。使えないときは IllegalStateException（GameModel は先に canUse を確かめる）。 */
    public final Effect play(PoliticianInfo user, PoliticianInfo target) {
        if (!canUse(user, target)) {
            throw new IllegalStateException(name + "は使えない");
        }
        return effect(user, target);
    }

    /** カードの効果。子クラスが実装する。 */
    protected abstract Effect effect(PoliticianInfo user, PoliticianInfo target);
}
