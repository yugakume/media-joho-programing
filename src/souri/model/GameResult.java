// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** ゲームの最終結果（権力の順位）。View の結果画面に渡す。 */
public final class GameResult {
    private final List<PoliticianInfo> ranking;

    GameResult(List<PoliticianInfo> ranking) {
        this.ranking = Collections.unmodifiableList(new ArrayList<PoliticianInfo>(ranking));
    }

    /** 権力の多い順（同点なら資金の多い順、それも同じなら手番の順）。 */
    public List<PoliticianInfo> getRanking() { return ranking; }

    /** 優勝者。 */
    public PoliticianInfo getWinner() { return ranking.get(0); }
}
