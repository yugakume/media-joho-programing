// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** ゲーム開始時の設定（名前・期数・初期の当選回数）。 */
public final class GameSettings {
    private final List<String> names;
    private final int maxTerms;
    private final int initialWins;

    /**
     * @param names 4人の名前
     * @param maxTerms 期数（お試し3・ふつう8・本格15）
     * @param initialWins 開始時の当選回数（通常0。デモでは3など）
     */
    public GameSettings(List<String> names, int maxTerms, int initialWins) {
        if (names.size() != Balance.PLAYERS) {
            throw new IllegalArgumentException("名前は" + Balance.PLAYERS + "人分: " + names.size());
        }
        if (maxTerms < 1) {
            throw new IllegalArgumentException("期数は1以上: " + maxTerms);
        }
        this.names = Collections.unmodifiableList(new ArrayList<String>(names));
        this.maxTerms = maxTerms;
        this.initialWins = Math.max(0, initialWins);
    }

    public List<String> getNames() { return names; }
    public int getMaxTerms() { return maxTerms; }
    public int getInitialWins() { return initialWins; }
}
