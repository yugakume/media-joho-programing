// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * Model の変化を View に知らせる窓口（自作の Observer）。
 * 通知の順番：onDiceRolled → onMoved → onEvent（マス）→ onStateChanged。
 * java.util.Observer は Java 9 以降で非推奨のため使わない。
 */
public interface GameListener {
    /** 数値・手番・局面が変わったとき（画面を描き直す）。 */
    void onStateChanged();
    /** サイコロを振ったとき。 */
    void onDiceRolled(PoliticianInfo who, int value);
    /** コマが動いたとき。 */
    void onMoved(PoliticianInfo who, int from, int to);
    /** マス・カード・ガチャなどの出来事が起きたとき。 */
    void onEvent(GameEvent event);
    /** 期末の処理（選挙・政権・役職・収支）が終わったとき。 */
    void onTermEnded(TermResult result);
    /** ゲームが終わったとき。 */
    void onGameOver(GameResult result);
}
