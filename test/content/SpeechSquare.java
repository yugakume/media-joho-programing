// 担当：金子
package content;

/** 演説マス。権力が3増える。 */
public final class SpeechSquare extends Square {
    /** 【仮】演説で増える権力（要件定義書 7.2）。Balance へ移す候補。 */
    public static final int POWER = 3;

    public SpeechSquare() {
        super("speech", "演説");
    }

    @Override
    protected Effect baseEffect(KariPlayer p, int roll) {
        return Effect.self(getId(), p.getName() + "は街頭で演説した", POWER, 0);
    }
}
