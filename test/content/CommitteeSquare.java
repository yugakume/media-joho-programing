// 担当：金子
package content;

/** 委員会マス。サイコロの出目と同じだけ権力が増える【仮：出目＝権力】。 */
public final class CommitteeSquare extends Square {
    public CommitteeSquare() {
        super("committee", "委員会");
    }

    @Override
    protected Effect baseEffect(KariPlayer p, int roll) {
        return Effect.self(getId(), p.getName() + "は委員会で質問した（出目" + roll + "）", roll, 0);
    }
}
