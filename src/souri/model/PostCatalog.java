// 担当：久米（接続仕様。実装は金子の役職データ）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

/**
 * GameModel が役職を割り当てるときに使う、役職データの一覧（インタフェース）。
 * 金子の Post 子クラスを返す実装を、GameContent から渡してもらう。
 */
public interface PostCatalog {
    Post primeMinister();
    Post secretaryGeneral();
    Post minister();
    Post oppositionLeader();
    Post committeeChair();
    Post rankAndFile();
    Post ronin();
}
