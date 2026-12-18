// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/** ゲームの局面。局面ごとに受け付ける操作が決まっている。 */
public enum Phase {
    /** 開始前。 */
    NOT_STARTED,
    /** 生まれガチャを引く。drawBackground だけ受け付ける。 */
    GACHA,
    /** 手番を進める。rollDice・playCard・endTurn を受け付ける。 */
    PLAYING,
    /** 期末：選挙資金を決める。setElectionFund・resolveTermEnd を受け付ける。 */
    TERM_END,
    /** 期末の結果を表示中。startNextTerm だけ受け付ける。 */
    TERM_RESULT,
    /** ゲーム終了。 */
    GAME_OVER
}
