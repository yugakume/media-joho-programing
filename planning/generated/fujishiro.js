window.TEAM_RECORDS = window.TEAM_RECORDS || {};
window.TEAM_RECORDS["fujishiro"] = [
  {
    "id": "w01-fujishiro",
    "weekId": "w01",
    "status": "作業中",
    "steps": [
      "日本語を表示する小さなSwing画面を作り、IEDのjava -versionとjava -jarの結果を記録する。",
      "1280×720で盤面、4人の権力・資金、サイコロボタンを配置する。Model未接続なら仮データと明記する。",
      "画面写真・実行コマンド・確認環境を残す。IEDへ接続できなければブロック理由と利用予定を記録する。"
    ],
    "dependencies": [
      {
        "id": "w01-kume",
        "kind": "integration"
      }
    ],
    "evidence": [
      "久米が本日の画面作業を代行。Java 21のヘッドレス環境でJARのSwing描画・ボタン操作・日本語タイトルの字形を確認。Issue #3。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "IEDでJava版と通常のウィンドウ起動を実機確認する。",
    "handoff": "仮データの画面サンプルはprototypes/w01。モデル結合は未確認。",
    "updatedAt": "2026-12-04",
    "label": "画面の骨組み・IED起動",
    "deliverable": "1280×720の盤面、4人の状態、サイコロボタンを仮データで表示。IEDでJava版・日本語表示を確認。",
    "acceptance": "IEDでjava -jarが起動し、日本語が読める。バージョン・実行結果・画面写真を残す。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w01-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w01-fujishiro。週：2026-12-04〜2026-12-10（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：同じAPI仕様で3人の成果物をビルドし、GUIなしで4人×3ターンの1期を進める。IEDで日本語JARを起動する。\n今回の成果物：1280×720の盤面、4人の状態、サイコロボタンを仮データで表示。IEDでJava版・日本語表示を確認。\n具体的な手順：\n1. 日本語を表示する小さなSwing画面を作り、IEDのjava -versionとjava -jarの結果を記録する。\n2. 1280×720で盤面、4人の権力・資金、サイコロボタンを配置する。Model未接続なら仮データと明記する。\n3. 画面写真・実行コマンド・確認環境を残す。IEDへ接続できなければブロック理由と利用予定を記録する。\n完了条件：IEDでjava -jarが起動し、日本語が読める。バージョン・実行結果・画面写真を残す。\n依存：w01-kume（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w01。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w02-fujishiro",
    "weekId": "w02",
    "status": "未確認",
    "steps": [
      "サイコロと次の人ボタンをControllerへ接続し、GameListenerの通知で再描画する。",
      "手札の一覧と選択、対象選択、カード使用後の更新を実装する。",
      "4人の12ターンを画面だけで回し、簡易期末画面まで到達する。二重押しも確認する。"
    ],
    "dependencies": [
      {
        "id": "w01-kume",
        "kind": "integration"
      },
      {
        "id": "w01-kaneko",
        "kind": "integration"
      },
      {
        "id": "w01-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "操作・手札・期末画面",
    "deliverable": "ボタンをControllerに接続。手札選択、カード使用、簡易期末画面を表示。",
    "acceptance": "手札のカードを選んで使え、使用後の手札と4人の数値が再描画される。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w02-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w02-fujishiro。週：2026-12-11〜2026-12-17（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：12月18日の授業に向け、GUIでサイコロ・移動・マス効果・手番交代が通り、4人で基本の1期を遊べる試遊版を用意する。\n今回の成果物：ボタンをControllerに接続。手札選択、カード使用、簡易期末画面を表示。\n具体的な手順：\n1. サイコロと次の人ボタンをControllerへ接続し、GameListenerの通知で再描画する。\n2. 手札の一覧と選択、対象選択、カード使用後の更新を実装する。\n3. 4人の12ターンを画面だけで回し、簡易期末画面まで到達する。二重押しも確認する。\n完了条件：手札のカードを選んで使え、使用後の手札と4人の数値が再描画される。\n依存：w01-kume（結合前に確認）, w01-kaneko（結合前に確認）, w01-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w02。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w03-fujishiro",
    "weekId": "w03",
    "status": "未確認",
    "steps": [
      "期末に選挙資金を入力できる画面を作り、残高を超える値や不正入力を扱う。",
      "当落・政権・役職・収支の表示を通知に接続する。",
      "GUIのみで1期から2期へ進め、入力不正でも停止しない確認結果を残す。"
    ],
    "dependencies": [
      {
        "id": "w02-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "期末の操作を通す",
    "deliverable": "選挙資金の入力、当落・政権・役職・収支の表示、次の期への操作。",
    "acceptance": "画面操作だけで1期から2期へ進み、資金不足や入力不正でも停止しない。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w03-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w03-fujishiro。週：2026-12-18〜2026-12-24（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：12月18日の授業で4人が基本の1期を試遊。以降は見つかったバグ修正と調整を優先し、未実装の必須機能も埋める。\n今回の成果物：選挙資金の入力、当落・政権・役職・収支の表示、次の期への操作。\n具体的な手順：\n1. 期末に選挙資金を入力できる画面を作り、残高を超える値や不正入力を扱う。\n2. 当落・政権・役職・収支の表示を通知に接続する。\n3. GUIのみで1期から2期へ進め、入力不正でも停止しない確認結果を残す。\n完了条件：画面操作だけで1期から2期へ進み、資金不足や入力不正でも停止しない。\n依存：w02-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w03。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w04-fujishiro",
    "weekId": "w04",
    "status": "未確認",
    "steps": [
      "文字切れ、二重押下、操作案内のうち1点を選ぶ。",
      "表示環境と再現操作、画面写真を残す。",
      "修正候補または問題なしの確認結果を担当記録に書く。"
    ],
    "dependencies": [
      {
        "id": "w03-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "表示・入力を1点整理",
    "deliverable": "画面の文字切れ・二重押下・操作案内のいずれかを確認。",
    "acceptance": "画面写真と確認結果、または修正候補を1件共有する。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w04-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w04-fujishiro。週：2026-12-25〜2026-12-31（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：休暇中の低負荷枠。各自の担当を1点確認し、再現手順と休み明けの修正順を残す。\n今回の成果物：画面の文字切れ・二重押下・操作案内のいずれかを確認。\n具体的な手順：\n1. 文字切れ、二重押下、操作案内のうち1点を選ぶ。\n2. 表示環境と再現操作、画面写真を残す。\n3. 修正候補または問題なしの確認結果を担当記録に書く。\n完了条件：画面写真と確認結果、または修正候補を1件共有する。\n依存：w03-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w04。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w05-fujishiro",
    "weekId": "w05",
    "status": "未確認",
    "steps": [
      "タイトル・準備・期数選択・メイン・期末・結果の各画面を起動する。",
      "到達できる画面、仮表示、未接続、未実装を区別する。",
      "IED確認の残りと必須画面の作業順を記録する。"
    ],
    "dependencies": [
      {
        "id": "w04-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "画面一覧の不足確認",
    "deliverable": "タイトル・準備・期数選択・メイン・期末・結果の状態一覧。",
    "acceptance": "必須画面の不足とIED起動確認の残りが一覧になっている。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w05-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w05-fujishiro。週：2027-01-01〜2027-01-07（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：休暇中の低負荷枠。必須機能一覧の全項目に担当と状態を付け、1/14までの残作業を決める。\n今回の成果物：タイトル・準備・期数選択・メイン・期末・結果の状態一覧。\n具体的な手順：\n1. タイトル・準備・期数選択・メイン・期末・結果の各画面を起動する。\n2. 到達できる画面、仮表示、未接続、未実装を区別する。\n3. IED確認の残りと必須画面の作業順を記録する。\n完了条件：必須画面の不足とIED起動確認の残りが一覧になっている。\n依存：w04-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w05。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w06-fujishiro",
    "weekId": "w06",
    "status": "未確認",
    "steps": [
      "タイトル・4人の準備・期数選択・簡易ガチャ・結果画面を接続する。",
      "タイトルから15期の結果画面まで操作し、再開始も確認する。",
      "担当スライドを含む3人の発表章立てをまとめ、足りない画面資料を洗い出す。"
    ],
    "dependencies": [
      {
        "id": "w05-kume",
        "kind": "integration"
      },
      {
        "id": "w05-kaneko",
        "kind": "integration"
      },
      {
        "id": "w05-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "必須画面完成",
    "deliverable": "タイトル・準備・ガチャ簡易表示・結果画面まで接続。全員のスライド章立てをまとめる。",
    "acceptance": "タイトルから15期の結果まで画面操作で到達し、再開始できる。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w06-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w06-fujishiro。週：2027-01-08〜2027-01-14（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：requirements.md第11章の必須機能を全件確認し、15期を結果画面まで通しプレイする。\n今回の成果物：タイトル・準備・ガチャ簡易表示・結果画面まで接続。全員のスライド章立てをまとめる。\n具体的な手順：\n1. タイトル・4人の準備・期数選択・簡易ガチャ・結果画面を接続する。\n2. タイトルから15期の結果画面まで操作し、再開始も確認する。\n3. 担当スライドを含む3人の発表章立てをまとめ、足りない画面資料を洗い出す。\n完了条件：タイトルから15期の結果まで画面操作で到達し、再開始できる。\n依存：w05-kume（結合前に確認）, w05-kaneko（結合前に確認）, w05-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w06。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w07-fujishiro",
    "weekId": "w07",
    "status": "未確認",
    "steps": [
      "画面写真と担当スライドをそろえる。",
      "発表のデモ手順を決め、予備のデモ動画を録画して再生確認する。",
      "3人で7分±30秒の通しリハーサルを行い、実測時間と改善点を残す。"
    ],
    "dependencies": [
      {
        "id": "w06-kume",
        "kind": "integration"
      },
      {
        "id": "w06-kaneko",
        "kind": "integration"
      },
      {
        "id": "w06-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "画面資料・録画・リハ",
    "deliverable": "画面写真、担当スライド、予備デモ動画。3人の7分リハを進行。",
    "acceptance": "7分±30秒の実測記録と、再生できる予備動画がある。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w07-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w07-fujishiro。週：2027-01-15〜2027-01-21（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：通しプレイ計3回、IEDで提出候補JARを確認し、7分±30秒のリハーサルを行う。\n今回の成果物：画面写真、担当スライド、予備デモ動画。3人の7分リハを進行。\n具体的な手順：\n1. 画面写真と担当スライドをそろえる。\n2. 発表のデモ手順を決め、予備のデモ動画を録画して再生確認する。\n3. 3人で7分±30秒の通しリハーサルを行い、実測時間と改善点を残す。\n完了条件：7分±30秒の実測記録と、再生できる予備動画がある。\n依存：w06-kume（結合前に確認）, w06-kaneko（結合前に確認）, w06-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w07。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w08-fujishiro",
    "weekId": "w08",
    "status": "未確認",
    "steps": [
      "ViewとControllerの役割を通知の流れに沿って整理する。",
      "担当説明と実行例の写真をまとめ、文責を明記する。",
      "感想を追加し、入力→Model→通知→再描画を自分の言葉で説明できるか確認する。"
    ],
    "dependencies": [
      {
        "id": "w07-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "画面・実行例の初稿",
    "deliverable": "View・Controllerの説明、実行例の写真、感想。",
    "acceptance": "文責があり、入力→Model→通知→再描画の流れを説明できる。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w08-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w08-fujishiro。週：2027-01-22〜2027-01-28（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：発表日確定に合わせて発表準備を維持し、3人全員が担当説明と感想の初稿を用意する。\n今回の成果物：View・Controllerの説明、実行例の写真、感想。\n具体的な手順：\n1. ViewとControllerの役割を通知の流れに沿って整理する。\n2. 担当説明と実行例の写真をまとめ、文責を明記する。\n3. 感想を追加し、入力→Model→通知→再描画を自分の言葉で説明できるか確認する。\n完了条件：文責があり、入力→Model→通知→再描画の流れを説明できる。\n依存：w07-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w08。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w09-fujishiro",
    "weekId": "w09",
    "status": "未確認",
    "steps": [
      "金子の説明を読み、画面操作との食い違いを記録する。",
      "実行例・画面説明・クラス名を提出候補のコードと一致させる。",
      "久米に自分の説明を確認してもらい、指摘と対応を記録する。"
    ],
    "dependencies": [
      {
        "id": "w08-kume",
        "kind": "integration"
      },
      {
        "id": "w08-kaneko",
        "kind": "integration"
      },
      {
        "id": "w08-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "実行例・設計図の整合確認",
    "deliverable": "金子の説明を読み、実行例と画面説明を修正。久米は藤代の説明を確認。",
    "acceptance": "写真・クラス図・クラス名が提出候補のコードと一致する。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w09-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w09-fujishiro。週：2027-01-29〜2027-02-04（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：3人分の初稿・考察・付録を統合し、見出し・文責・図・ページ番号のそろったPDFを作る。\n今回の成果物：金子の説明を読み、実行例と画面説明を修正。久米は藤代の説明を確認。\n具体的な手順：\n1. 金子の説明を読み、画面操作との食い違いを記録する。\n2. 実行例・画面説明・クラス名を提出候補のコードと一致させる。\n3. 久米に自分の説明を確認してもらい、指摘と対応を記録する。\n完了条件：写真・クラス図・クラス名が提出候補のコードと一致する。\n依存：w08-kume（結合前に確認）, w08-kaneko（結合前に確認）, w08-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w09。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w10-fujishiro",
    "weekId": "w10",
    "status": "未確認",
    "steps": [
      "提出候補のJARをIEDで起動し、日本語表示とリソース読込を確認する。",
      "画面写真をPDFで開き、文字が読めるか確認する。",
      "実行した版・環境・結果と残る不具合の優先度を記録する。"
    ],
    "dependencies": [
      {
        "id": "w09-kume",
        "kind": "integration"
      },
      {
        "id": "w09-kaneko",
        "kind": "integration"
      },
      {
        "id": "w09-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "IED再確認・画面最終確認",
    "deliverable": "IEDでJAR、リソース読込、日本語表示を再確認。写真の可読性を確認。",
    "acceptance": "実行した版・環境・結果を残し、残る不具合の優先度に3人が合意する。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w10-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w10-fujishiro。週：2027-02-05〜2027-02-11（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：3人でPDFを読み合わせ、クリーン環境でJARを再確認。重大な未解決事項をなくす。\n今回の成果物：IEDでJAR、リソース読込、日本語表示を再確認。写真の可読性を確認。\n具体的な手順：\n1. 提出候補のJARをIEDで起動し、日本語表示とリソース読込を確認する。\n2. 画面写真をPDFで開き、文字が読めるか確認する。\n3. 実行した版・環境・結果と残る不具合の優先度を記録する。\n完了条件：実行した版・環境・結果を残し、残る不具合の優先度に3人が合意する。\n依存：w09-kume（結合前に確認）, w09-kaneko（結合前に確認）, w09-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w10。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w11-fujishiro",
    "weekId": "w11",
    "status": "未確認",
    "steps": [
      "提出されたJARを確認用に取得し、指定環境で起動する。",
      "正しい版・日本語表示・データ読込を確認する。",
      "結果を記録し、取り違えがあれば久米へ伝える。"
    ],
    "dependencies": [
      {
        "id": "w10-kume",
        "kind": "integration"
      },
      {
        "id": "w10-kaneko",
        "kind": "integration"
      },
      {
        "id": "w10-fujishiro",
        "kind": "integration"
      }
    ],
    "evidence": [],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "",
    "handoff": "",
    "updatedAt": null,
    "label": "提出JARの確認",
    "deliverable": "提出されたJARを指定環境で起動し、提出物の取り違えを確認。",
    "acceptance": "正しい版が起動し、日本語・データ読込が機能することを記録する。",
    "owner": "fujishiro",
    "prompt": "私は藤代です。https://github.com/yugakume/media-joho-programing の w11-fujishiro を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/fujishiro.json の w11-fujishiro。週：2027-02-12〜2027-02-16（JST・仮日程）。\n担当：画面・入力・IED動作確認。Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。\n今週の全体ゴール：2/13を内部提出目標にPDFとJARを提出し、受領を確認。正式期限は2/16 23:59 JST。\n今回の成果物：提出されたJARを指定環境で起動し、提出物の取り違えを確認。\n具体的な手順：\n1. 提出されたJARを確認用に取得し、指定環境で起動する。\n2. 正しい版・日本語表示・データ読込を確認する。\n3. 結果を記録し、取り違えがあれば久米へ伝える。\n完了条件：正しい版が起動し、日本語・データ読込が機能することを記録する。\n依存：w10-kume（結合前に確認）, w10-kaneko（結合前に確認）, w10-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/fujishiro/w11。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/Main.java、src/souri/view/、src/souri/controller/、test/ui/、docs/report/fujishiro.md、planning/tasks/fujishiro.json、planning/generated/fujishiro.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner fujishiro と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、久米さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  }
];
