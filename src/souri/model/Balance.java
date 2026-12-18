// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * ゲームの数値をまとめた定数。テストプレイで調整するときは、ここだけを直す。
 * 【仮】はすべて 2026-12-18 時点の仮の値（docs/contracts.md の合意どおり）。
 */
public final class Balance {
    private Balance() {
    }

    /** 人数。 */
    public static final int PLAYERS = 4;
    /** 1期あたり、1人が動くターン数。 */
    public static final int TURNS_PER_TERM = 3;
    /** 権力の初期値【仮】。 */
    public static final int INITIAL_POWER = 10;
    /** 資金の初期値【仮】。 */
    public static final int INITIAL_FUNDS = 20;
    /** 最初に配る手札の枚数【仮】。 */
    public static final int INITIAL_HAND = 2;
    /** 手札の上限。 */
    public static final int HAND_LIMIT = 5;
    /** 盤面を1周したときの資金ボーナス【仮】。 */
    public static final int LAP_BONUS_FUNDS = 5;

    /** 総選挙：サイコロ2個＋補正がこの値以上なら当選。 */
    public static final int ELECTION_LINE = 7;
    /** 総選挙：権力がこの値ごとに当選判定 +1【仮】。 */
    public static final int POWER_PER_ELECTION_BONUS = 20;
    /** 総選挙：選挙資金がこの値ごとに当選判定 +1【仮】。 */
    public static final int FUNDS_PER_ELECTION_BONUS = 5;
    /** 総選挙：現職（前の期に当選している）の補正【仮】。 */
    public static final int INCUMBENT_BONUS = 1;
    /** 総選挙：浪人の「地元回り」補正【仮】。 */
    public static final int RONIN_BONUS = 1;

    /** 期末：当選回数1回あたりの権力【仮】。 */
    public static final int POWER_PER_WIN = 2;
    /** 期末：全員に入る資金の基本収入【仮】。 */
    public static final int BASE_INCOME = 5;
    /** 期末：権力がこの値ごとに資金 +1【仮】（権力→金の循環）。 */
    public static final int POWER_PER_INCOME = 10;
    /** 政権交代を起こした党の議員へのボーナス権力。 */
    public static final int REGIME_CHANGE_BONUS = 20;
}
