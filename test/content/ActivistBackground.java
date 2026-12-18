// 担当：金子
package content;

/** 出自「市民活動家」（R）。演説マス2倍、支援者の集まりマス半分。 */
public final class ActivistBackground extends Background {
    public ActivistBackground() {
        super("activist", "市民活動家", "草野 根子");
    }

    @Override
    public String getDescription() {
        return "演説マスの効果が2倍、支援者の集まりマスの効果が半分";
    }

    @Override
    protected double multiplierFor(String squareId) {
        if ("speech".equals(squareId)) {
            return 2.0;
        }
        if ("supporters".equals(squareId)) {
            return 0.5;
        }
        return 1.0;
    }
}
