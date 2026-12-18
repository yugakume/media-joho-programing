// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.List;

/**
 * 議員の読み取り専用の窓口（インタフェース）。
 * マス・カード・画面には、この型だけを渡す。値の変更は GameModel だけが行う（MVC の約束）。
 */
public interface PoliticianInfo {
    /** 0〜3 の番号（手番の順）。 */
    int getIndex();
    /** プレイヤー名。 */
    String getName();
    /** 所属党。 */
    Party getParty();
    /** 所属党が今の与党なら true。 */
    boolean isRuling();
    /** 出自（ガチャ前は null）。 */
    Background getBackground();
    /** 今の役職。 */
    Post getPost();
    /** 権力ポイント（勝敗を決める得点）。 */
    int getPower();
    /** 資金。 */
    int getFunds();
    /** 当選回数。 */
    int getWins();
    /** 盤面上の位置（0 がスタート）。 */
    int getPosition();
    /** 次の総選挙の当選判定に加わる補正（カードなどで増減）。 */
    int getElectionBonus();
    /** 落選中（浪人）なら true。 */
    boolean isRonin();
    /** 4人の中で権力1位なら true（同点なら全員 true）。 */
    boolean isTopPower();
    /** ついている疑惑マーク（読み取り専用）。 */
    List<Suspicion> getSuspicions();
    /** 手札（読み取り専用）。 */
    List<Card> getHand();
}
