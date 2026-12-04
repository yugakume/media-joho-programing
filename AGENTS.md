# Claude / Codex 共通の作業入口

このリポジトリは久米・金子・藤代の3人で開発するJava / Swingのゲームです。

1. 作業前に `docs/ai-workflow.md`、`planning/team.json`、`docs/requirements.md`、`docs/tech-requirements.md`、`docs/contracts.md` を読む。
2. ユーザーが指定した担当者とタスクIDを確認し、`planning/tasks/<担当ID>.json` の該当タスクを読む。未指定なら担当者を推測せず確認する。タスクを探すには `python3 scripts/planning.py prompt w01-kume`（例）。
3. 最新の既定ブランチと作業ツリーを確認し、担当タスク用のブランチを使う。既存の未コミット変更を捨てない。既定ブランチへ直接pushしない。タスクの依存・既存実装を確認してから進める。
4. 担当の領域とタスク記録だけを編集する。ほかの担当領域・共有APIを変える必要があれば、先に変更案と影響を記録し、関係者の合意を得る。未確定のAPIを確定済みと扱わない。
5. `docs/requirements.md`の必須機能を優先する。提出ゲームはJava標準のみ、UTF-8、MVC / 自作GameListener。IEDで未実行ならIED確認済みと書かない。AI利用はユーザーの指示を踏まえ、授業の利用条件の確認状況を区別する。
6. 状態・実行結果・引継ぎは自分の `planning/tasks/<担当ID>.json` の対象レコードへ記録する。担当別JSONを実績の正本にする。別人の状態を推測で変えない。完了には成果の証拠・確認者・確認日が必要。AI単独で人の確認を代行しない。
7. 終了時に `python3 scripts/planning.py build --owner <担当ID>`、`python3 scripts/planning.py check` を実行する。ゲームのコードを変更した場合は、その変更に対応した動作確認も実行する。
8. 自分のタスクブランチをpushし、実在する既定ブランチにPRを出す。人のレビュー前に自動マージしない。PRにタスクID、変更点、実行した確認と未確認事項、次の人への引継ぎを書く。

カレンダー：`docs/calendar.html`。ローカルで開ける。手順詳細とAIへ渡す依頼文は各担当項目をクリックする。

計画・カレンダー・この運用の整備タスクでは、必要な共有ファイルを更新してよい。ゲーム実装の担当制限と混同しない。
