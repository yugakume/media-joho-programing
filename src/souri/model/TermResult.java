// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 1期分の期末の結果（選挙・政権・役職・収支）。View の期末画面に渡す。 */
public final class TermResult {

    /** 議員1人分の期末の結果。 */
    public static final class Entry {
        private final PoliticianInfo politician;
        private final boolean elected;
        private final int electionRoll;
        private final int electionBonus;
        private final List<String> exposedSuspicions;
        private final String postName;
        private final int powerGain;
        private final int fundsGain;

        Entry(PoliticianInfo politician, boolean elected, int electionRoll, int electionBonus,
              List<String> exposedSuspicions, String postName, int powerGain, int fundsGain) {
            this.politician = politician;
            this.elected = elected;
            this.electionRoll = electionRoll;
            this.electionBonus = electionBonus;
            this.exposedSuspicions = Collections.unmodifiableList(new ArrayList<String>(exposedSuspicions));
            this.postName = postName;
            this.powerGain = powerGain;
            this.fundsGain = fundsGain;
        }

        public PoliticianInfo getPolitician() { return politician; }
        /** 当選したら true。 */
        public boolean isElected() { return elected; }
        /** 総選挙のサイコロ2個の合計（逮捕などで判定しなかったら 0）。 */
        public int getElectionRoll() { return electionRoll; }
        /** 総選挙の補正の合計。 */
        public int getElectionBonus() { return electionBonus; }
        /** この期末に発覚した疑惑の名前。 */
        public List<String> getExposedSuspicions() { return exposedSuspicions; }
        /** 新しい役職名。 */
        public String getPostName() { return postName; }
        /** 期末に加算した権力。 */
        public int getPowerGain() { return powerGain; }
        /** 期末に加算した資金。 */
        public int getFundsGain() { return fundsGain; }
    }

    private final int term;
    private final boolean dissolved;
    private final List<Entry> entries;
    private final Party rulingParty;
    private final boolean regimeChanged;
    private final List<String> messages;

    TermResult(int term, boolean dissolved, List<Entry> entries, Party rulingParty,
               boolean regimeChanged, List<String> messages) {
        this.term = term;
        this.dissolved = dissolved;
        this.entries = Collections.unmodifiableList(new ArrayList<Entry>(entries));
        this.rulingParty = rulingParty;
        this.regimeChanged = regimeChanged;
        this.messages = Collections.unmodifiableList(new ArrayList<String>(messages));
    }

    /** 何期目の結果か（1 から）。 */
    public int getTerm() { return term; }
    /** 解散で期末になったなら true。 */
    public boolean isDissolved() { return dissolved; }
    /** 4人分の結果（手番の順）。 */
    public List<Entry> getEntries() { return entries; }
    /** 次の期の与党。 */
    public Party getRulingParty() { return rulingParty; }
    /** 政権交代が起きたら true。 */
    public boolean isRegimeChanged() { return regimeChanged; }
    /** 画面に順番に出す文。 */
    public List<String> getMessages() { return messages; }
}
