// 担当：金子
package content;

/**
 * 解散カード（国会系）。総理大臣のみ使える（浪人・大臣以下・野党は不可）。
 * 効果：すぐ期末にして総選挙を始める（進行フラグは GameModel 側が処理する想定）。
 */
public final class DissolutionCard extends Card {
    public DissolutionCard() {
        super("dissolution", "解散", false);
    }

    @Override
    public String getDescription() {
        return "総理のみ：すぐ期末にして総選挙を始める";
    }

    @Override
    protected boolean canUseBy(KariPlayer user, KariPlayer target) {
        return user.getPost() != null && user.getPost().isPrimeMinister();
    }

    @Override
    protected Effect effect(KariPlayer user, KariPlayer target) {
        return Effect.self(getId(), user.getName() + "が衆議院を解散した（即期末）", 0, 0);
    }
}
