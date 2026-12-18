// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * マス・カード・ガチャなどで起きた出来事。View はダイアログとまめちしきの表示に使う。
 */
public final class GameEvent {
    /** 出来事の種類。 */
    public enum Kind {
        /** 生まれガチャを引いた。 */
        GACHA,
        /** マスに止まった。 */
        SQUARE,
        /** 盤面を1周した。 */
        LAP,
        /** カードを使った。 */
        CARD,
        /** カードを使えなかった（何も変わっていない）。 */
        CARD_REJECTED,
        /** カードを引いた。 */
        DRAW,
        /** 手札があふれて捨てた。 */
        DISCARD,
        /** 解散で期末になった。 */
        DISSOLUTION
    }

    private final Kind kind;
    private final PoliticianInfo actor;
    private final PoliticianInfo target;
    private final String sourceId;
    private final String message;
    private final Effect effect;

    public GameEvent(Kind kind, PoliticianInfo actor, PoliticianInfo target,
                     String sourceId, String message, Effect effect) {
        this.kind = kind;
        this.actor = actor;
        this.target = target;
        this.sourceId = sourceId;
        this.message = message;
        this.effect = effect;
    }

    public Kind getKind() { return kind; }
    /** 出来事を起こした議員。 */
    public PoliticianInfo getActor() { return actor; }
    /** 相手（いなければ null）。 */
    public PoliticianInfo getTarget() { return target; }
    /** マス・カードなどの ID（まめちしきのキー。なければ null）。 */
    public String getSourceId() { return sourceId; }
    /** 画面に出す文。 */
    public String getMessage() { return message; }
    /** 効果（なければ null）。 */
    public Effect getEffect() { return effect; }

    @Override
    public String toString() {
        return "[" + kind + "] " + message;
    }
}
