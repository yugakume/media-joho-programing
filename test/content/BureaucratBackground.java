// 担当：金子
package content;

/** 出自「官僚出身」（SR）。委員会マス2倍、メディアマス半分。 */
public final class BureaucratBackground extends Background {
    public BureaucratBackground() {
        super("bureaucrat", "官僚出身", "霞 律子");
    }

    @Override
    public String getDescription() {
        return "委員会マスの効果が2倍、メディアマスの効果が半分";
    }

    @Override
    protected double multiplierFor(String squareId) {
        if ("committee".equals(squareId)) {
            return 2.0;
        }
        if ("media".equals(squareId)) {
            return 0.5;
        }
        return 1.0;
    }
}
