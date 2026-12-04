/** 授業の初回確認用。4人が3周すると期末に達する。 */
public final class TurnCheck {
    private static final int PLAYERS = 4;
    private static final int ROUNDS = 3;
    private int turns;

    public int currentPlayer() {
        return termEnded() ? 0 : turns % PLAYERS + 1;
    }

    public boolean termEnded() {
        return turns == PLAYERS * ROUNDS;
    }

    public void endTurn() {
        if (termEnded()) {
            throw new IllegalStateException("期末処理待ち");
        }
        turns++;
    }

    public static void main(String[] args) {
        TurnCheck game = new TurnCheck();
        for (int round = 1; round <= ROUNDS; round++) {
            for (int player = 1; player <= PLAYERS; player++) {
                if (game.currentPlayer() != player || game.termEnded()) {
                    throw new AssertionError("手番または終了時点が不正");
                }
                System.out.printf("%d周目: プレイヤー%d%n", round, player);
                game.endTurn();
            }
        }
        if (!game.termEnded() || game.currentPlayer() != 0) {
            throw new AssertionError("12ターンで期末に達していない");
        }
        try {
            game.endTurn();
            throw new AssertionError("期末に追加の手番を受け付けた");
        } catch (IllegalStateException expected) {
            System.out.println("期末: 12ターン完了。追加の手番は不可。");
        }
    }
}
