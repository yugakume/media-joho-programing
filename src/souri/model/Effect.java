// 担当：久米（設計：金子の test/content/Effect.java を共有型として採用）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * マス・カードが返す効果。マスやカードは議員を直接書き換えず、この値を返す。
 * 反映（0 で止める処理を含む）は GameModel が1か所で行う。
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
    private final int cardsToDraw;
    private final boolean dissolution;

    /** 単体対象の効果を作る（toTarget が true なら相手への増減として扱う）。 */
    public Effect(String sourceId, String message, boolean toTarget,
                  int powerDelta, int fundsDelta, int electionBonusDelta) {
        this(sourceId, message, toTarget,
                toTarget ? 0 : powerDelta,
                toTarget ? 0 : fundsDelta,
                toTarget ? 0 : electionBonusDelta,
                toTarget ? powerDelta : 0,
                toTarget ? fundsDelta : 0,
                toTarget ? electionBonusDelta : 0,
                null, 0, false);
    }

    /** 自分・相手それぞれの増減と、付与する疑惑マークを指定して作る。 */
    public Effect(String sourceId, String message, boolean toTarget,
                  int selfPower, int selfFunds, int selfElection,
                  int targetPower, int targetFunds, int targetElection,
                  Suspicion addedSuspicion) {
        this(sourceId, message, toTarget, selfPower, selfFunds, selfElection,
                targetPower, targetFunds, targetElection, addedSuspicion, 0, false);
    }

    /** すべての項目を指定して作る（カードを引く・解散を含む）。 */
    public Effect(String sourceId, String message, boolean toTarget,
                  int selfPower, int selfFunds, int selfElection,
                  int targetPower, int targetFunds, int targetElection,
                  Suspicion addedSuspicion, int cardsToDraw, boolean dissolution) {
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
        this.cardsToDraw = cardsToDraw;
        this.dissolution = dissolution;
    }

    /** 自分の権力・資金だけが変わる効果。 */
    public static Effect self(String sourceId, String message, int powerDelta, int fundsDelta) {
        return new Effect(sourceId, message, false, powerDelta, fundsDelta, 0);
    }

    /** カードを引く効果（カードマス用）。 */
    public static Effect drawCards(String sourceId, String message, int count) {
        return new Effect(sourceId, message, false, 0, 0, 0, 0, 0, 0, null, count, false);
    }

    /** 解散の効果（その場で期末にする）。 */
    public static Effect dissolve(String sourceId, String message) {
        return new Effect(sourceId, message, false, 0, 0, 0, 0, 0, 0, null, 0, true);
    }

    /** 自分の権力・資金の増減だけを差し替えた効果を返す（出自の倍率で使う）。 */
    public Effect withDeltas(int newPower, int newFunds) {
        return new Effect(sourceId, message, toTarget,
                newPower, newFunds, electionBonusDelta,
                targetPowerDelta, targetFundsDelta, targetElectionBonusDelta,
                addedSuspicion, cardsToDraw, dissolution);
    }

    /** まめちしき・表示名を引くための ID（マス・カードの ID）。 */
    public String getSourceId() { return sourceId; }
    /** 画面のログに出す文。 */
    public String getMessage() { return message; }
    /** 主に相手へ作用する効果なら true。 */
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
    /** 引くカードの枚数。 */
    public int getCardsToDraw() { return cardsToDraw; }
    /** 解散（その場で期末にする）なら true。 */
    public boolean isDissolution() { return dissolution; }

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
