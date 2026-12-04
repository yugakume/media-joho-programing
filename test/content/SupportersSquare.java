// 担当：金子
package content;

/** 支援者の集まりマス。資金が5増える。 */
public final class SupportersSquare extends Square {
    /** 【仮】増える資金（要件定義書 7.2）。 */
    public static final int FUNDS = 5;

    public SupportersSquare() {
        super("supporters", "支援者の集まり");
    }

    @Override
    protected Effect baseEffect(KariPlayer p, int roll) {
        return Effect.self(getId(), p.getName() + "は後援会の集まりで支援を受けた", 0, FUNDS);
    }
}
