// 担当：久米（接続仕様。実装は金子）
// AI利用：Claude Code で作成し、担当者が内容を確認する（TA確認済み 2026-12-18）
package souri.model;

import java.util.List;

/**
 * ゲームの中身（盤面・山札・出自・役職）を GameModel に渡す窓口（インタフェース）。
 * GameModel はこの型だけを知り、マスやカードの子クラスの種類は知らない（ポリモーフィズム）。
 */
public interface GameContent {
    /** 盤面のマスを、スタートから順に並べて返す（新しいリストを返すこと）。 */
    List<Square> createBoard();
    /** 山札のカードを返す（新しいリストを返すこと。順番は GameModel が混ぜる）。 */
    List<Card> createDeck();
    /** 生まれガチャの候補。 */
    List<Background> backgroundCandidates();
    /** 役職データ。 */
    PostCatalog postCatalog();
}
