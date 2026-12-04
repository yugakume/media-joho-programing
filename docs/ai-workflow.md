# 3人がそれぞれのClaude / Codexから進める手順

## 初回だけ準備する

1. 自分のGitHubアカウントでこのリポジトリを開く。久米・金子・藤代それぞれが書き込み権限を持つか確認し、必要な招待を受諾する。メンバー名とGitHubユーザー名は別物なので推測で割り当てない。
2. 自分のClaude / Codexへこのリポジトリを接続する。GitHub接続は各自のアカウントで行い、認証情報を共有しない。
3. この整備PRをレビュー・取り込みした後、最新の既定ブランチを取得する。取り込み前に試す場合は `codex/team-weekly-workflow` ブランチを使う（作業のPR先は実在する既定ブランチ）。
4. `AGENTS.md` と `CLAUDE.md` が読めることを確認する。自分の名前と担当IDは下表のとおり。
5. `docs/calendar.html` をブラウザで開く。リポジトリ一式を取得すれば、サーバーやnpmの準備なしで使える。GitHubのファイル画面はHTMLをそのまま実行しない。

| 名前 | 担当ID | 主担当 | 自分の進捗記録 | 推奨の確認者 |
|---|---|---|---|---|
| 久米 | `kume` | 進行・共有API・結合 | `planning/tasks/kume.json` | 金子 |
| 金子 | `kaneko` | マス・カード・出自・説明データ | `planning/tasks/kaneko.json` | 藤代 |
| 藤代 | `fujishiro` | 画面・入力・IED動作確認 | `planning/tasks/fujishiro.json` | 久米 |

担当は既存MDの案を引き継いだもの。金子・藤代の担当交換が必要なら、3人で合意して `planning/team.json` と週次計画を一緒に更新する。

## 毎週の開始方法

カレンダーで**自分の週の担当項目**を押し、「依頼文をコピー」で表示された文を自分のClaude / Codexへ貼る。例：

> 私は久米です。AGENTS.mdとdocs/ai-workflow.mdを読み、w01-kumeを進めてください。依存先と既存実装を確認し、担当記録と引継ぎを更新してPRにしてください。

HTMLを開かず、リポジトリ上でAIに次のコマンドを実行させても同じ依頼文を取り出せる。

```sh
python3 scripts/planning.py prompt w01-kume
python3 scripts/planning.py prompt w01-kaneko
python3 scripts/planning.py prompt w01-fujishiro
```

### 開始時にAIがすること

- 自分の担当ID・タスクIDと対象週を確認する。今日の日付だけで未完了の過去タスクを飛ばさない。
- `git status --short --branch` と `git remote -v` を確認。可能なら `git fetch origin` で最新を取得する。
- 最新の既定ブランチはGitHubのリポジトリ情報または `git remote show origin` で確認する。作成時は `claude/friendly-cori-o1slob` であり、`main` は存在しない。新しく接続したAIが `main` を推測で作らない。
- 最新の既定ブランチから `work/kume/w01` など自分のタスク用ブランチを作る。途中の変更がある場合は捨てず、既存のタスクブランチか別worktreeで保護する。
- タスクJSON、共有契約、既存コードと依存先の実績を読む。手元にある実装を作り直さない。
- 担当タスクだけを「作業中」にし、`updatedAt` をJSTの日付で更新する。日付不明なら実際の日付を確認する。

## 同時作業を衝突させない設計

- **進捗の正本は担当別JSON。** 3人が同じMarkdownの進捗表を書き換えない。自分のファイル内の対象タスクだけ変更する。
- ソースの担当範囲は `planning/team.json`。金子のマス等と久米の進行は同じModelでも別の責任範囲。藤代はMain・View・Controllerを担当する。
- 共有型・共有APIは久米が取りまとめる。金子・藤代は変更案を `handoff` やPRに書き、3人で合意してから `docs/contracts.md` に残す。
- 金子は合意した共通型で効果を作る。藤代は合意したAPIと仮データで画面を作る。共有型が未確定でも独立部分は進め、未結合を完了と扱わない。
- `dependencies.kind = integration` は**結合前**の依存。独立作業の開始を止めるものではない。`start` は着手前に完了が必要な依存。
- README・全体計画・共有仕様・カレンダー本体は、通常の担当タスクでは無断で編集しない。運用そのものを改善する依頼では更新してよい。
- レポートの初稿も `docs/report/kume.md`・`kaneko.md`・`fujishiro.md` に分ける。統合は久米が行う。

## タスク記録の書き方

担当JSONのレコードにある `steps` は作業手順、`dependencies` は依存先。次の実績欄を対象タスクだけ更新する。

| 項目 | 記録する内容 |
|---|---|
| `status` | 未確認／未着手／作業中／確認待ち／完了／ブロック |
| `evidence` | 文字列の配列。PR・コミット、実行コマンド、環境、結果、画面写真の場所など。例：`["test/coreの確認用mainを実行。4人×3ターンと期末到達を確認（ローカル、Java版を記載）"]` |
| `reviewedBy` | 人が実際に確認したときだけ、確認者の担当ID。主担当と同じ人にはしない |
| `reviewedAt` | 確認したJSTの日付 `YYYY-MM-DD`。未確認は `null` |
| `blocker` | 止まっている理由・助けが必要な相手。なければ空文字 |
| `nextAction` | 次にすること・対応予定。ブロックなら必須 |
| `handoff` | 次の担当が使うAPI、使い方、残りの作業、繰越先と理由 |
| `updatedAt` | 実績を更新したJSTの日付。未記録は `null` |

**未確認と未着手は区別する。** 作業が終わったAIはまず「確認待ち」にする。他の人が実行結果と完了条件を確認してから「完了」にする。証拠・確認者・確認日がない完了記録は検証でエラーになる。Gitの状態だけでは人の確認は証明できないため、確認した人が記録内容に責任を持つ。

1日以上止まったら理由・支援先・次の対応を書いて「ブロック」にする。日程を過去にさかのぼって書き換えず、元の記録に繰越先と理由を残す。

## 終了時とPR

久米の例（他の人は `--owner` を自分のIDに置き換える）：

```sh
python3 scripts/planning.py build --owner kume
python3 scripts/planning.py check
```

- `build --owner` は**自分の生成データだけ**を更新する。JSONと対応する `planning/generated/<担当ID>.js` を一緒にコミットする。カレンダーHTML本体は3人とも編集しなくてよい。
- ゲームの変更に対応した確認を実行し、実行できなかった項目は未確認として残す。IEDで未実行のままIED確認済みにしない。
- 自分のブランチへpushし、最新の既定ブランチ宛てにPRを作る。PRテンプレートにタスクID・検証結果・引継ぎを書く。AIが人のレビューを省略してマージしない。
- PRのURLが分かったら必要に応じて証拠に追加し、同じブランチへ更新をpushする。
- 確認者が他の人のJSONを直接編集する必要はない。PRのレビューで結果を返し、主担当が実際の確認者と日付を自分のJSONへ反映する。
- レビュー・取り込み後に全員が最新の既定ブランチをpullすると、それぞれのHTMLに同じ共有実績が表示される。開きっぱなしなら再読み込みする。**push前／PR取り込み前の記録は他の人の既定ブランチにはまだ反映されない。**

GitHub Actionsの計画チェックは、記録形式・依存関係・生成データの整合を検証する。人の確認やJavaの動作確認を代行しない。

## カレンダーを使う・渡す

- 通常は `docs/calendar.html` をブラウザで開く。すべての担当項目がボタンで、キーボードからも操作できる。
- URL末尾の `#w01-kaneko` のようなタスクIDで、その担当項目を直接選択できる。
- 表示は担当JSONから生成したJSを読み込む。ローカルストレージは使わず、別PC間の共有はGitで行う。
- HTMLだけを1ファイルで渡す場合：

```sh
python3 scripts/planning.py export --output /任意の保存先/team-calendar.html
```

出力した単体HTMLは書き出した時点のスナップショット。以降の実績を含めるには再出力する。ホスティングやGitHub Pagesの有効化は、このファイル構成とは別の設定。

## 全体の予定を変更する場合（久米が取りまとめ）

`docs/weekly-plan.json` が期間・全体ゴール・3人の成果物の正本、`planning/team.json` が担当範囲の正本。変更は3人で合意し、`docs/weekly-plan.md`等の関連資料にも反映する。週の追加・削除時は全員分のタスクJSONもそろえる。

```sh
python3 scripts/planning.py build
python3 scripts/planning.py check
```

全員分の生成は全体計画を変えるPRだけで行う。通常の週次作業は自分の `--owner` だけを使う。
