// 担当：金子
package content;

/**
 * 【仮】マス・カードが返す効果。久米の GameEvent と未合意のため、テスト専用。
 * マス・カードは議員を直接書き換えず、この値を返す案（反映は GameModel 側）。
 * w02拡張：自分と相手の両方に効果があるカード（応援演説）と、疑惑マーク付与（裏金の誘惑）に対応。
 */
public final class Effect {
    private final String sourceId;
    private final String message;
    private final boolean toTarget;
    private final int powerDelta;
    private final int fundsDelta;
    private final int electionBonusDelta;
    private final int targetPowerDelta;
    private final int targetFundsDelta;
    private final int targetElectionBonusDelta;
    private final Suspicion addedSuspicion;

    /** 単体対象の効果を作る（従来の互換コンストラクタ）。 */
    public Effect(String sourceId, String message, boolean toTarget,
                  int powerDelta, int fundsDelta, int electionBonusDelta) {
        this(sourceId, message, toTarget,
                toTarget ? 0 : powerDelta,
                toTarget ? 0 : fundsDelta,
                toTarget ? 0 : electionBonusDelta,
                toTarget ? powerDelta : 0,
                toTarget ? fundsDelta : 0,
                toTarget ? electionBonusDelta : 0,
                null);
    }

    /** 自分・相手それぞれの増減と付与する疑惑マークを指定して効果を作る。 */
    public Effect(String sourceId, String message, boolean toTarget,
                  int selfPower, int selfFunds, int selfElection,
                  int targetPower, int targetFunds, int targetElection,
                  Suspicion addedSuspicion) {
        this.sourceId = sourceId;
        this.message = message;
        this.toTarget = toTarget;
        this.powerDelta = selfPower;
        this.fundsDelta = selfFunds;
        this.electionBonusDelta = selfElection;
        this.targetPowerDelta = targetPower;
        this.targetFundsDelta = targetFunds;
        this.targetElectionBonusDelta = targetElection;
        this.addedSuspicion = addedSuspicion;
    }

    /** 自分の権力・資金だけが変わる効果を作る。 */
    public static Effect self(String sourceId, String message, int powerDelta, int fundsDelta) {
        return new Effect(sourceId, message, false, powerDelta, fundsDelta, 0);
    }

    /** 自分の権力・資金変化だけを差し替えた効果を返す（出自の倍率で使う）。 */
    public Effect withDeltas(int newPower, int newFunds) {
        return new Effect(sourceId, message, toTarget,
                newPower, newFunds, electionBonusDelta,
                targetPowerDelta, targetFundsDelta, targetElectionBonusDelta,
                addedSuspicion);
    }

    /** まめちしき・表示名を引くためのID（マス・カードのID）。 */
    public String getSourceId() { return sourceId; }
    /** 画面のログに出す文。 */
    public String getMessage() { return message; }
    /** 主に相手（対象）へ作用するカードなら true。 */
    public boolean isToTarget() { return toTarget; }
    /** 自分の権力の増減。 */
    public int getPowerDelta() { return powerDelta; }
    /** 自分の資金の増減。 */
    public int getFundsDelta() { return fundsDelta; }
    /** 自分の次の総選挙の当選判定の増減。 */
    public int getElectionBonusDelta() { return electionBonusDelta; }
    /** 相手の権力の増減。 */
    public int getTargetPowerDelta() { return targetPowerDelta; }
    /** 相手の資金の増減。 */
    public int getTargetFundsDelta() { return targetFundsDelta; }
    /** 相手の次の総選挙の当選判定の増減。 */
    public int getTargetElectionBonusDelta() { return targetElectionBonusDelta; }
    /** 付与される疑惑マーク（なければ null）。 */
    public Suspicion getAddedSuspicion() { return addedSuspicion; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(message);
        sb.append(String.format("（自分: 権力%+d、資金%+d、選挙%+d", powerDelta, fundsDelta, electionBonusDelta));
        if (targetPowerDelta != 0 || targetFundsDelta != 0 || targetElectionBonusDelta != 0) {
            sb.append(String.format(" ／ 相手: 権力%+d、資金%+d、選挙%+d",
                    targetPowerDelta, targetFundsDelta, targetElectionBonusDelta));
        }
        if (addedSuspicion != null) {
            sb.append(" ／ 疑惑: ").append(addedSuspicion.getName());
        }
        sb.append("）");
        return sb.toString();
    }
}
