window.TEAM_RECORDS = window.TEAM_RECORDS || {};
window.TEAM_RECORDS["kume"] = [
  {
    "id": "w01-kume",
    "weekId": "w01",
    "status": "確認待ち",
    "steps": [
      "tech-requirements.md第4章を開き、GameModelとGameListenerの引数・戻り値・通知順を3人で確認し、contracts.mdへ合意を残す。",
      "GameSettings、GameResult、GameEvent、TermResult、Politicianの最低限の項目をそろえ、共有型を先にPRにする。",
      "4人が順に3回ずつ動く確認用mainをtest/coreに用意し、12ターンと期末到達のログを残す。build.sh・jar.shを整える。"
    ],
    "dependencies": [],
    "evidence": [
      "Java 21で4人×3周、12ターン後の期末と追加操作拒否を確認。Issue #2。",
      "2026-12-18：src/souri/model に共有型（PoliticianInfo・Politician・Party・Effect・GameSettings・GameEvent・TermResult・GameResult・GameListener・Phase・Dice・Balance）とGameModelを実装。",
      "2026-12-18：sh scripts/check-core.sh で javac --release 8 とtest/core/CoreCheckを実行し OK（62件）。4人×3ターン→期末、サイコロ前の手番終了・二重サイコロ・期末中の操作の拒否、通知順を確認（Java 21.0.13）。",
      "2026-12-18：contracts.md に金子の質問1〜9への回答・共有API・仮ルールを記録。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "金子・藤代が contracts.md の12/18の合意と共有APIを確認し、表の各自の欄を更新する。",
    "handoff": "共有APIは docs/contracts.md「12/18の共有API」。確認は sh scripts/check-core.sh \u003c出力先>。jar.sh は藤代の souri.Main ができてから追加する。",
    "updatedAt": "2026-12-18",
    "label": "進行API・1期の進行",
    "deliverable": "GameSettings・GameResultを含む共有型、GameModelとGameListenerの引数・戻り値・通知順を文書で確定。4人×3ターンの進行とbuild.sh・jar.shを用意。",
    "acceptance": "他の2人が共有型の使い方を説明でき、コンソールに12ターンと期末到達が表示される。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w01-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w01-kume。週：2026-12-04〜2026-12-10（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：同じAPI仕様で3人の成果物をビルドし、GUIなしで4人×3ターンの1期を進める。IEDで日本語JARを起動する。\n今回の成果物：GameSettings・GameResultを含む共有型、GameModelとGameListenerの引数・戻り値・通知順を文書で確定。4人×3ターンの進行とbuild.sh・jar.shを用意。\n具体的な手順：\n1. tech-requirements.md第4章を開き、GameModelとGameListenerの引数・戻り値・通知順を3人で確認し、contracts.mdへ合意を残す。\n2. GameSettings、GameResult、GameEvent、TermResult、Politicianの最低限の項目をそろえ、共有型を先にPRにする。\n3. 4人が順に3回ずつ動く確認用mainをtest/coreに用意し、12ターンと期末到達のログを残す。build.sh・jar.shを整える。\n完了条件：他の2人が共有型の使い方を説明でき、コンソールに12ターンと期末到達が表示される。\n依存：なし\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w01。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w02-kume",
    "weekId": "w02",
    "status": "作業中",
    "steps": [
      "前週の3人のPRと接続仕様を確認し、統合に必要な共有型をそろえる。",
      "ControllerからrollDiceとendTurnを呼び、移動・状態変更・期末の通知を発行する。",
      "GUIで4人×3ターンを操作し、画面とModelの位置・権力・資金・現在プレイヤーが一致することを確認する。"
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
    "evidence": [
      "2026-12-18：Model側の rollDice / endTurn と移動・状態変更・期末の通知を実装し、CoreCheckで通知順を確認。GUI結合は未実施。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "藤代の画面（souri.view）ができたら Controller から rollDice・endTurn を呼び、GUIで4人×3ターンを確認する。",
    "handoff": "Controllerは GameModel の公開メソッドだけを呼ぶ。フェーズ外の操作は例外になるので、ボタンの有効・無効を getPhase()/hasRolled() で切り替える。",
    "updatedAt": "2026-12-18",
    "label": "画面とModelの結合",
    "deliverable": "Controllerから進行APIを呼び、GameListenerで状態・移動・期末を通知。",
    "acceptance": "GUIで4人の12ターンを回し、画面とModelの現在プレイヤー・数値が一致する。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w02-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w02-kume。週：2026-12-11〜2026-12-17（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：12月18日の授業に向け、GUIでサイコロ・移動・マス効果・手番交代が通り、4人で基本の1期を遊べる試遊版を用意する。\n今回の成果物：Controllerから進行APIを呼び、GameListenerで状態・移動・期末を通知。\n具体的な手順：\n1. 前週の3人のPRと接続仕様を確認し、統合に必要な共有型をそろえる。\n2. ControllerからrollDiceとendTurnを呼び、移動・状態変更・期末の通知を発行する。\n3. GUIで4人×3ターンを操作し、画面とModelの位置・権力・資金・現在プレイヤーが一致することを確認する。\n完了条件：GUIで4人の12ターンを回し、画面とModelの現在プレイヤー・数値が一致する。\n依存：w01-kume（結合前に確認）, w01-kaneko（結合前に確認）, w01-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w02。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w03-kume",
    "weekId": "w03",
    "status": "作業中",
    "steps": [
      "当落・政権・役職・収支の処理順を確認し、同点・全員落選のルールをcontracts.mdに合意として記録する。",
      "期末処理から次の期へ進める。役職条件・出自補正は金子のデータを呼び、UIの計算をModelへ集める。",
      "当選、落選、政権交代、同点の例を確認し、収支が二重加算されないログを残す。"
    ],
    "dependencies": [
      {
        "id": "w02-kume",
        "kind": "integration"
      }
    ],
    "evidence": [
      "2026-12-18：resolveTermEnd（疑惑→総選挙→政権→役職→収入）と startNextTerm を実装。CoreCheckで当選・逮捕による浪人・政権交代・同点維持・役職割当・二重処理の拒否・最終順位を確認。",
      "2026-12-18：同点・全員落選・総理不在のルールを contracts.md「仮で決めた動作」に記録（3人の合意待ち）。",
      "2026-12-18：金子 PR #9 の Post.isEligible・Background の補正・浪人のカード制限を src に反映し、CoreCheckで総理の空席・出自補正・浪人のカード拒否を確認。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "",
    "nextAction": "金子の GameContent / PostCatalog 実装で CoreCheck の仮データを置き換えて同じ確認を通す。",
    "handoff": "仮ルールは【仮】として contracts.md に記載。変える場合は合意記録表に1行追加してから Balance / GameModel を直す。",
    "updatedAt": "2026-12-18",
    "label": "選挙・政権・役職・収支",
    "deliverable": "当落、政権判定、役職決定、期末加算。全員落選・同点時の扱いも仕様化。",
    "acceptance": "当選・落選・政権交代・同点の確認結果と、二重加算しない結果を記録する。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w03-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w03-kume。週：2026-12-18〜2026-12-24（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：12月18日の授業で4人が基本の1期を試遊。以降は見つかったバグ修正と調整を優先し、未実装の必須機能も埋める。\n今回の成果物：当落、政権判定、役職決定、期末加算。全員落選・同点時の扱いも仕様化。\n具体的な手順：\n1. 当落・政権・役職・収支の処理順を確認し、同点・全員落選のルールをcontracts.mdに合意として記録する。\n2. 期末処理から次の期へ進める。役職条件・出自補正は金子のデータを呼び、UIの計算をModelへ集める。\n3. 当選、落選、政権交代、同点の例を確認し、収支が二重加算されないログを残す。\n完了条件：当選・落選・政権交代・同点の確認結果と、二重加算しない結果を記録する。\n依存：w02-kume（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w03。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w04-kume",
    "weekId": "w04",
    "status": "未確認",
    "steps": [
      "手番または期末の気になる動作を1つ選ぶ。",
      "再現できる操作・期待結果・実際の結果を記録する。問題なしの場合も確認した範囲を書く。",
      "休み明けの修正候補に優先度と次の対応を付ける。"
    ],
    "dependencies": [
      {
        "id": "w03-kume",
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
    "label": "進行の不具合を1点整理",
    "deliverable": "ターン・期末の不具合、または問題がなかった確認記録を1件。",
    "acceptance": "再現手順・期待結果・実際の結果・次の対応が書かれている。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w04-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w04-kume。週：2026-12-25〜2026-12-31（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：休暇中の低負荷枠。各自の担当を1点確認し、再現手順と休み明けの修正順を残す。\n今回の成果物：ターン・期末の不具合、または問題がなかった確認記録を1件。\n具体的な手順：\n1. 手番または期末の気になる動作を1つ選ぶ。\n2. 再現できる操作・期待結果・実際の結果を記録する。問題なしの場合も確認した範囲を書く。\n3. 休み明けの修正候補に優先度と次の対応を付ける。\n完了条件：再現手順・期待結果・実際の結果・次の対応が書かれている。\n依存：w03-kume（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w04。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w05-kume",
    "weekId": "w05",
    "status": "未確認",
    "steps": [
      "requirements.md第11章を開き、進行の必須機能を列挙する。",
      "3・8・15期の選択と終了条件を実装に照らし、未確認と未実装を分ける。",
      "残作業に優先度・依存先・1/14までの対応順を付ける。"
    ],
    "dependencies": [
      {
        "id": "w04-kume",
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
    "label": "期数・終了条件の確認",
    "deliverable": "3・8・15期の選択と終了条件の不足、残修正の見積もり。",
    "acceptance": "残作業に担当・優先度・依存関係を記し、未確認項目を明示する。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w05-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w05-kume。週：2027-01-01〜2027-01-07（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：休暇中の低負荷枠。必須機能一覧の全項目に担当と状態を付け、1/14までの残作業を決める。\n今回の成果物：3・8・15期の選択と終了条件の不足、残修正の見積もり。\n具体的な手順：\n1. requirements.md第11章を開き、進行の必須機能を列挙する。\n2. 3・8・15期の選択と終了条件を実装に照らし、未確認と未実装を分ける。\n3. 残作業に優先度・依存先・1/14までの対応順を付ける。\n完了条件：残作業に担当・優先度・依存関係を記し、未確認項目を明示する。\n依存：w04-kume（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w05。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w06-kume",
    "weekId": "w06",
    "status": "未確認",
    "steps": [
      "必須一覧から進行の残りを実装し、生まれガチャ・期数選択・勝敗を接続する。",
      "3期・8期の終了を確認してから、15期を結果画面まで通す。",
      "必須機能一覧に確認結果と証拠を付け、未達があれば完了にせず残作業を記録する。"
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
    "label": "15期完走・勝敗",
    "deliverable": "生まれガチャ、3・8・15期の進行、役職・収支・勝敗まで残りの進行を完成。",
    "acceptance": "15期で終了して権力ランキングが出る。必須項目の進行部分に確認記録がある。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w06-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w06-kume。週：2027-01-08〜2027-01-14（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：requirements.md第11章の必須機能を全件確認し、15期を結果画面まで通しプレイする。\n今回の成果物：生まれガチャ、3・8・15期の進行、役職・収支・勝敗まで残りの進行を完成。\n具体的な手順：\n1. 必須一覧から進行の残りを実装し、生まれガチャ・期数選択・勝敗を接続する。\n2. 3期・8期の終了を確認してから、15期を結果画面まで通す。\n3. 必須機能一覧に確認結果と証拠を付け、未達があれば完了にせず残作業を記録する。\n完了条件：15期で終了して権力ランキングが出る。必須項目の進行部分に確認記録がある。\n依存：w05-kume（結合前に確認）, w05-kaneko（結合前に確認）, w05-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w06。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w07-kume",
    "weekId": "w07",
    "status": "未確認",
    "steps": [
      "3期・固定出目で発表に使うデモを作り、通常の乱数動作と区別する。",
      "ソースとclassを含むJARを作り、IEDでリソース読込も確認する。",
      "計3回の通し確認を全員で記録し、概要・設計スライドをまとめる。"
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
    "label": "JAR・デモ・全体スライド",
    "deliverable": "3期・固定出目のデモ、ソースとclassを含むJAR、概要・設計スライド。",
    "acceptance": "IEDでデータ読込も含め動くJARと、計3回の通し確認記録がある。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w07-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w07-kume。週：2027-01-15〜2027-01-21（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：通しプレイ計3回、IEDで提出候補JARを確認し、7分±30秒のリハーサルを行う。\n今回の成果物：3期・固定出目のデモ、ソースとclassを含むJAR、概要・設計スライド。\n具体的な手順：\n1. 3期・固定出目で発表に使うデモを作り、通常の乱数動作と区別する。\n2. ソースとclassを含むJARを作り、IEDでリソース読込も確認する。\n3. 計3回の通し確認を全員で記録し、概要・設計スライドをまとめる。\n完了条件：IEDでデータ読込も含め動くJARと、計3回の通し確認記録がある。\n依存：w06-kume（結合前に確認）, w06-kaneko（結合前に確認）, w06-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w07。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w08-kume",
    "weekId": "w08",
    "status": "未確認",
    "steps": [
      "提出候補のコードと全体クラス図を見直す。",
      "表紙・概要・全体設計と自分のプログラム説明を執筆し、文責を明記する。",
      "感想を追加し、発表日が確定していれば担当説明と質疑の準備も確認する。"
    ],
    "dependencies": [
      {
        "id": "w07-kume",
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
    "label": "概要・設計・進行の初稿",
    "deliverable": "表紙・概要・全体設計と自分のプログラム説明、感想。",
    "acceptance": "文責を明記し、図と実装が対応している。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w08-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w08-kume。週：2027-01-22〜2027-01-28（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：発表日確定に合わせて発表準備を維持し、3人全員が担当説明と感想の初稿を用意する。\n今回の成果物：表紙・概要・全体設計と自分のプログラム説明、感想。\n具体的な手順：\n1. 提出候補のコードと全体クラス図を見直す。\n2. 表紙・概要・全体設計と自分のプログラム説明を執筆し、文責を明記する。\n3. 感想を追加し、発表日が確定していれば担当説明と質疑の準備も確認する。\n完了条件：文責を明記し、図と実装が対応している。\n依存：w07-kume（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w08。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w09-kume",
    "weekId": "w09",
    "status": "未確認",
    "steps": [
      "3人の初稿を同じ版にそろえて1つのPDFへまとめる。",
      "考察、行番号付きコード付録、文責一覧を加える。",
      "見出し・図・ページ番号と提出要件を確認し、全員へPDFを渡す。"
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
    "label": "統合・考察・コード付録",
    "deliverable": "全体PDF、考察、行番号付きコード付録、文責一覧。",
    "acceptance": "レポート構成と提出要件の抜けを一覧で確認し、3人にPDFを渡す。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w09-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w09-kume。週：2027-01-29〜2027-02-04（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：3人分の初稿・考察・付録を統合し、見出し・文責・図・ページ番号のそろったPDFを作る。\n今回の成果物：全体PDF、考察、行番号付きコード付録、文責一覧。\n具体的な手順：\n1. 3人の初稿を同じ版にそろえて1つのPDFへまとめる。\n2. 考察、行番号付きコード付録、文責一覧を加える。\n3. 見出し・図・ページ番号と提出要件を確認し、全員へPDFを渡す。\n完了条件：レポート構成と提出要件の抜けを一覧で確認し、3人にPDFを渡す。\n依存：w08-kume（結合前に確認）, w08-kaneko（結合前に確認）, w08-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w09。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w10-kume",
    "weekId": "w10",
    "status": "未確認",
    "steps": [
      "提出候補のコミットとPDF・JARの版を対応させる。",
      "表紙・文責・感想・図・コード付録の欠落や空欄を確認する。",
      "3人で読み合わせ、重大な未解決事項があれば対応の担当を決める。"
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
    "label": "PDF・JARの最終候補",
    "deliverable": "提出候補の版とコミットを固定し、付録の欠落とファイル構成を確認。",
    "acceptance": "空欄・文責漏れ・コード欠落がなく、提出物とコミットが対応する。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w10-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w10-kume。週：2027-02-05〜2027-02-11（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：3人でPDFを読み合わせ、クリーン環境でJARを再確認。重大な未解決事項をなくす。\n今回の成果物：提出候補の版とコミットを固定し、付録の欠落とファイル構成を確認。\n具体的な手順：\n1. 提出候補のコミットとPDF・JARの版を対応させる。\n2. 表紙・文責・感想・図・コード付録の欠落や空欄を確認する。\n3. 3人で読み合わせ、重大な未解決事項があれば対応の担当を決める。\n完了条件：空欄・文責漏れ・コード欠落がなく、提出物とコミットが対応する。\n依存：w09-kume（結合前に確認）, w09-kaneko（結合前に確認）, w09-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w10。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w11-kume",
    "weekId": "w11",
    "status": "未確認",
    "steps": [
      "授業の案内で提出先を確認し、2/16 23:59 JSTまでの提出に備える。",
      "内部目標2/13までにPDFとJARを指定先へ提出する。",
      "提出日時・版・受領画面を記録し、3人へ見える形で保存する。"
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
    "label": "提出・版の記録",
    "deliverable": "PDF・JARの提出と提出日時・版・受領画面の記録。",
    "acceptance": "授業指定の提出先で受領を確認し、3人が記録を見られる。",
    "owner": "kume",
    "prompt": "私は久米です。https://github.com/yugakume/media-joho-programing の w11-kume を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kume.json の w11-kume。週：2027-02-12〜2027-02-16（JST・仮日程）。\n担当：進行・共有API・結合。GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。\n今週の全体ゴール：2/13を内部提出目標にPDFとJARを提出し、受領を確認。正式期限は2/16 23:59 JST。\n今回の成果物：PDF・JARの提出と提出日時・版・受領画面の記録。\n具体的な手順：\n1. 授業の案内で提出先を確認し、2/16 23:59 JSTまでの提出に備える。\n2. 内部目標2/13までにPDFとJARを指定先へ提出する。\n3. 提出日時・版・受領画面を記録し、3人へ見える形で保存する。\n完了条件：授業指定の提出先で受領を確認し、3人が記録を見られる。\n依存：w10-kume（結合前に確認）, w10-kaneko（結合前に確認）, w10-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kume/w11。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）、build.sh、jar.sh、test/core/、docs/report/kume.md、planning/tasks/kume.json、planning/generated/kume.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kume と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、金子さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  }
];
