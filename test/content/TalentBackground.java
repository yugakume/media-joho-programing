// 担当：金子
package content;

/** 出自「タレント出身」（SR）。メディアマスの効果が2倍。 */
public final class TalentBackground extends Background {
    public TalentBackground() {
        super("talent", "タレント出身", "映見 光");
    }

    @Override
    protected double multiplierFor(String squareId) {
        return "media".equals(squareId) ? 2.0 : 1.0;
    }

    @Override
    public String getDescription() {
        return "メディアマスの効果が2倍（失言イベントが起こりやすい）";
    }
}
