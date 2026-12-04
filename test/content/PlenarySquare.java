// 担当：金子
package content;

/** 本会議マス。与党なら権力+5、野党なら資金+3。 */
public final class PlenarySquare extends Square {
    /** 与党が得る権力（要件定義書 7.2）。 */
    public static final int RULING_POWER = 5;
    /** 野党が得る資金（要件定義書 7.2）。 */
    public static final int OPPOSITION_FUNDS = 3;

    public PlenarySquare() {
        super("plenary", "本会議");
    }

    @Override
    protected Effect baseEffect(KariPlayer p, int roll) {
        if (p.isRuling()) {
            return Effect.self(getId(), p.getName() + "は与党として法案を通した", RULING_POWER, 0);
        }
        return Effect.self(getId(), p.getName() + "は野党として論戦で注目を集めた", 0, OPPOSITION_FUNDS);
    }
}
