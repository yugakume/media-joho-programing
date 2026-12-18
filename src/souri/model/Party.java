// 担当：久米
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/** 党。党名は架空（実在の党名と重ならないもの）。【仮】党名は3人で決め直してよい。 */
public enum Party {
    AOZORA("青空党"),
    WAKABA("若葉党");

    private final String displayName;

    Party(String displayName) {
        this.displayName = displayName;
    }

    /** 画面に出す党名。 */
    public String getDisplayName() {
        return displayName;
    }

    /** 相手の党。 */
    public Party other() {
        return this == AOZORA ? WAKABA : AOZORA;
    }
}
