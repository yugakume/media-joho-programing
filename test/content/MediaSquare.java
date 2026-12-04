// 担当：金子
package content;

/** メディアマス。出目4〜6で権力+4、1〜3で権力−2【仮：出目で半々にする】。 */
public final class MediaSquare extends Square {
    public static final int GOOD_POWER = 4;
    public static final int BAD_POWER = -2;

    public MediaSquare() {
        super("media", "メディア");
    }

    @Override
    protected Effect baseEffect(KariPlayer p, int roll) {
        if (roll >= 4) {
            return Effect.self(getId(), p.getName() + "の活動が好意的に報道された", GOOD_POWER, 0);
        }
        return Effect.self(getId(), p.getName() + "の発言が批判的に報道された", BAD_POWER, 0);
    }
}
