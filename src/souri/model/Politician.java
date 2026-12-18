// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 議員（プレイヤー1人分の状態）。値を変えるメソッドはパッケージ内（GameModel）からしか呼べない。
 * 外には読み取り専用の PoliticianInfo として渡す。
 */
public final class Politician implements PoliticianInfo {
    private final int index;
    private final String name;
    private final Party party;
    private Background background;
    private Post post;
    private int power = Balance.INITIAL_POWER;
    private int funds = Balance.INITIAL_FUNDS;
    private int wins;
    private int position;
    private int electionBonus;
    private int electionFund;
    private boolean ruling;
    private boolean ronin;
    private boolean topPower;
    private final List<Suspicion> suspicions = new ArrayList<Suspicion>();
    private final List<Card> hand = new ArrayList<Card>();

    Politician(int index, String name, Party party, Post initialPost, int initialWins) {
        this.index = index;
        this.name = name;
        this.party = party;
        this.post = initialPost;
        this.wins = initialWins;
    }

    @Override public int getIndex() { return index; }
    @Override public String getName() { return name; }
    @Override public Party getParty() { return party; }
    @Override public boolean isRuling() { return ruling; }
    @Override public Background getBackground() { return background; }
    @Override public Post getPost() { return post; }
    @Override public int getPower() { return power; }
    @Override public int getFunds() { return funds; }
    @Override public int getWins() { return wins; }
    @Override public int getPosition() { return position; }
    @Override public int getElectionBonus() { return electionBonus; }
    @Override public boolean isRonin() { return ronin; }
    @Override public boolean isTopPower() { return topPower; }
    @Override public List<Suspicion> getSuspicions() { return Collections.unmodifiableList(suspicions); }
    @Override public List<Card> getHand() { return Collections.unmodifiableList(hand); }

    /** 期末に使う選挙資金（期末の入力中だけ意味を持つ）。 */
    int getElectionFund() { return electionFund; }

    // ---- ここから下は GameModel だけが使う変更用メソッド ----

    void setBackground(Background background) { this.background = background; }
    void setPost(Post post) { this.post = post; }
    void setRuling(boolean ruling) { this.ruling = ruling; }
    void setRonin(boolean ronin) { this.ronin = ronin; }
    void setTopPower(boolean topPower) { this.topPower = topPower; }
    void setPosition(int position) { this.position = position; }
    void setElectionFund(int electionFund) { this.electionFund = electionFund; }
    void addWin() { wins++; }

    /** 権力を増減する。合意（2026-12-18）：0 未満にはしない。 */
    void addPower(int delta) { power = Math.max(0, power + delta); }
    /** 資金を増減する。合意（2026-12-18）：0 未満にはしない。 */
    void addFunds(int delta) { funds = Math.max(0, funds + delta); }
    void setFunds(int funds) { this.funds = Math.max(0, funds); }
    void addElectionBonus(int delta) { electionBonus += delta; }
    void resetElectionBonus() { electionBonus = 0; }

    void addSuspicion(Suspicion s) { suspicions.add(s); }
    void removeSuspicion(Suspicion s) { suspicions.remove(s); }
    void addCard(Card c) { hand.add(c); }
    Card removeCard(int handIndex) { return hand.remove(handIndex); }
    int handSize() { return hand.size(); }
}
