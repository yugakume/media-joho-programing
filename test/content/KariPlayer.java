// 担当：金子
package content;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 【仮】久米の Politician の代わりに、効果の確認だけに使うテスト専用の議員。
 * 提出用のモデルには入れない。共有型が合意できたら Politician に置き換える。
 * w02拡張：役職（Post）、疑惑マーク（Suspicion）、手札（Card）の簡易保持を追加。
 */
public final class KariPlayer {
    /** 【仮】初期の権力。要件にないため久米へ提案する。 */
    public static final int INITIAL_POWER = 10;
    /** 【仮】初期の資金。要件にないため久米へ提案する。 */
    public static final int INITIAL_FUNDS = 20;

    private final String name;
    private final boolean ruling;
    private final Background background;
    private Post post = new RankAndFilePost();
    private int wins;
    private int power = INITIAL_POWER;
    private int funds = INITIAL_FUNDS;
    private int electionBonus;
    private boolean topPower;
    private final List<Suspicion> suspicions = new ArrayList<Suspicion>();
    private final List<Card> hand = new ArrayList<Card>();

    /** 名前・与党かどうか・出自を指定して作る。出自がなければ null。 */
    public KariPlayer(String name, boolean ruling, Background background) {
        this.name = name;
        this.ruling = ruling;
        this.background = background;
        if (background != null) {
            this.power += background.initialPowerBonus();
            this.funds += background.initialFundsDelta();
        }
    }

    /** 自分側の効果を反映する（本番では GameModel が行う処理の代わり）。 */
    public void apply(Effect e) {
        power += e.getPowerDelta();
        funds += e.getFundsDelta();
        electionBonus += e.getElectionBonusDelta();
        if (e.getAddedSuspicion() != null) {
            suspicions.add(e.getAddedSuspicion());
        }
    }

    /** 相手側の効果を反映する（応援演説や週刊誌スクープなど対象がいるカード用）。 */
    public void applyAsTarget(Effect e) {
        power += e.getTargetPowerDelta();
        funds += e.getTargetFundsDelta();
        electionBonus += e.getTargetElectionBonusDelta();
    }

    /** 手札にカードを加える（確認用）。 */
    public void addCard(Card c) {
        hand.add(c);
    }

    /** 手札からカードを使う。使えない場合は手札・資金・権力を変えずに IllegalStateException を投げる。 */
    public Effect playFromHand(int index, KariPlayer target) {
        Card c = hand.get(index);
        Effect e = c.play(this, target);
        hand.remove(index);
        apply(e);
        if (target != null) {
            target.applyAsTarget(e);
        }
        return e;
    }

    public String getName() { return name; }
    public boolean isRuling() { return ruling; }
    public Background getBackground() { return background; }
    public Post getPost() { return post; }
    public void setPost(Post post) { this.post = post; }
    /** 浪人状態かどうか。 */
    public boolean isRonin() { return post != null && post.isRonin(); }
    public int getWins() { return wins; }
    public void setWins(int wins) { this.wins = wins; }
    public int getPower() { return power; }
    public void setFunds(int funds) { this.funds = funds; }
    public int getFunds() { return funds; }
    public int getElectionBonus() { return electionBonus; }
    /** 4人の中で権力1位か（本番では GameModel が判定する）。 */
    public boolean isTopPower() { return topPower; }
    public void setTopPower(boolean topPower) { this.topPower = topPower; }
    public List<Suspicion> getSuspicions() { return Collections.unmodifiableList(suspicions); }
    public List<Card> getHand() { return Collections.unmodifiableList(hand); }

    /** 確認ログ用の状態。 */
    public String status() {
        return String.format("権力%d 資金%d 選挙%+d 疑惑%d 手札%d",
                power, funds, electionBonus, suspicions.size(), hand.size());
    }
}
