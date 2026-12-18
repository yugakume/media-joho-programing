// 担当：金子
package content;

/**
 * カードの共通の型（抽象クラス）。使える条件と効果を子クラスが決める。
 * 【仮】使用不可なら play は例外にし、呼び出し側（GameModel）は何も変えない案。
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

    public String getId() { return id; }
    /** 表示名（表示モード対応は後で getName(mode) に広げる）。 */
    public String getName() { return name; }
    /** 画面や照合チェックに使うカードの説明文。 */
    public abstract String getDescription();
    /** 相手を指定するカードなら true。 */
    public boolean needsTarget() { return needsTarget; }
    /** 浪人中でも使えるカードなら true（標準は false：議員のみ【仮】）。 */
    protected boolean isUsableWhenRonin() { return false; }

    /** 使えるかどうか。target は対象（不要なら null）。 */
    public final boolean canUse(KariPlayer user, KariPlayer target) {
        if (user.isRonin() && !isUsableWhenRonin()) {
            return false;
        }
        if (needsTarget && (target == null || target == user)) {
            return false;
        }
        return canUseBy(user, target);
    }

    /** 子クラスごとの使用条件。標準は誰でも使える。 */
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return true;
    }

    /** 効果を返す。使えないときは IllegalStateException。 */
    public final Effect play(KariPlayer user, KariPlayer target) {
        if (!canUse(user, target)) {
            throw new IllegalStateException(name + "は使えない");
        }
        return effect(user, target);
    }

    /** カードの効果。子クラスが実装する。 */
    protected abstract Effect effect(KariPlayer user, KariPlayer target);
}
