# 総理大臣を目指せ！

久米・金子・藤代の3人で作る、Java / Swingの政治すごろくゲーム。

## 作業を始める

- **[クリックして使うHTMLカレンダー](docs/calendar.html)** — 担当項目ごとの手順・完了条件・Claude / Codexへの依頼文。リポジトリ全体を取得してブラウザで開く
- **[3人のClaude / Codex作業手順](docs/ai-workflow.md)** — 初回接続、担当範囲、ブランチ、PR、進捗と引継ぎ
- [今日の作業：2026年12月4日](docs/today-2026-12-04.md) — 90分の進め方と3人それぞれの成果物
- [役割分担と週次カレンダー](docs/weekly-plan.md) — 週ごとのゴール・担当・完了条件
- 共有する実績の正本：[久米](planning/tasks/kume.json) / [金子](planning/tasks/kaneko.json) / [藤代](planning/tasks/fujishiro.json)

Codexは `AGENTS.md`、Claudeは `CLAUDE.md` から同じルールを読みます。カレンダーで自分の項目を押し、依頼文をコピーして作業を開始できます。各自のJSONと対応する生成データをPRで取り込むと、全員のカレンダーに同じ記録が表示されます。

```sh
python3 scripts/planning.py check
python3 scripts/planning.py prompt w01-kume
```

## 仕様と資料

- [ゲーム要件](docs/requirements.md)
- [技術要件・担当間の接続仕様](docs/tech-requirements.md)
- [授業回ごとの開発計画](docs/plan.md)
- [授業資料](materials/README.md)

レポート締切は2027年2月16日（火）23:59 JST。授業日・発表日は確認待ち。週次計画の日付は管理上の仮置きで、予定を確定するものではありません。
