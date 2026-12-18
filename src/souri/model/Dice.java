// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.Random;

/**
 * 乱数をまとめたクラス。デモモードや確認用に、出目を固定できる。
 */
public final class Dice {
    private final Random random;
    private final int[] fixed;
    private int fixedIndex;

    /** 普通のサイコロ（seed を同じにすると同じ展開になる）。 */
    public Dice(long seed) {
        this.random = new Random(seed);
        this.fixed = null;
    }

    /** 出目を順番に固定したサイコロ（最後まで使ったら先頭に戻る）。デモ・確認用。 */
    public static Dice fixed(int... rolls) {
        for (int r : rolls) {
            if (r < 1 || r > 6) {
                throw new IllegalArgumentException("出目は1〜6: " + r);
            }
        }
        return new Dice(rolls);
    }

    private Dice(int[] rolls) {
        this.random = new Random(0);
        this.fixed = rolls.clone();
    }

    /** 1〜6 を返す。 */
    public int roll() {
        if (fixed != null) {
            int r = fixed[fixedIndex];
            fixedIndex = (fixedIndex + 1) % fixed.length;
            return r;
        }
        return random.nextInt(6) + 1;
    }

    /** 0〜n-1 を返す（山札を混ぜる・ガチャで使う）。出目固定でも普通の乱数を使う。 */
    public int nextInt(int n) {
        return random.nextInt(n);
    }
}
