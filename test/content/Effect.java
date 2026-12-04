// 担当：金子
package content;

/**
 * 【仮】マス・カードが返す効果。久米の GameEvent と未合意のため、テスト専用。
 * マス・カードは議員を直接書き換えず、この値を返す案（反映は GameModel 側）。
 */
public final class Effect {
    private final String sourceId;
    private final String message;
    private final boolean toTarget;
    private final int powerDelta;
    private final int fundsDelta;
    private final int electionBonusDelta;

    /** 効果を作る。toTarget が true なら、カードの対象（相手）に反映する。 */
    public Effect(String sourceId, String message, boolean toTarget,
                  int powerDelta, int fundsDelta, int electionBonusDelta) {
        this.sourceId = sourceId;
        this.message = message;
        this.toTarget = toTarget;
        this.powerDelta = powerDelta;
        this.fundsDelta = fundsDelta;
        this.electionBonusDelta = electionBonusDelta;
    }

    /** 自分の権力・資金だけが変わる効果を作る。 */
    public static Effect self(String sourceId, String message, int powerDelta, int fundsDelta) {
        return new Effect(sourceId, message, false, powerDelta, fundsDelta, 0);
    }

    /** 権力・資金の変化だけを差し替えた効果を返す（出自の倍率で使う）。 */
    public Effect withDeltas(int newPower, int newFunds) {
        return new Effect(sourceId, message, toTarget, newPower, newFunds, electionBonusDelta);
    }

    /** まめちしき・表示名を引くためのID（マス・カードのID）。 */
    public String getSourceId() { return sourceId; }
    /** 画面のログに出す文。 */
    public String getMessage() { return message; }
    /** 対象（相手）に反映するなら true。 */
    public boolean isToTarget() { return toTarget; }
    /** 権力の増減。 */
    public int getPowerDelta() { return powerDelta; }
    /** 資金の増減。 */
    public int getFundsDelta() { return fundsDelta; }
    /** 次の総選挙の当選判定の増減。 */
    public int getElectionBonusDelta() { return electionBonusDelta; }

    @Override
    public String toString() {
        return String.format("%s（権力%+d、資金%+d、選挙%+d%s）", message, powerDelta, fundsDelta,
                electionBonusDelta, toTarget ? "、相手へ" : "");
    }
}
