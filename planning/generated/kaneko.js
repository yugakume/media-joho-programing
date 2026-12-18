window.TEAM_RECORDS = window.TEAM_RECORDS || {};
window.TEAM_RECORDS["kaneko"] = [
  {
    "id": "w01-kaneko",
    "weekId": "w01",
    "status": "確認待ち",
    "steps": [
      "最初の5マス・6カードを一覧にし、効果・使用条件・資金や権力の変化を決める。",
      "合意したSquare型から演説マスを呼び、権力+3を確認する。同じ仕組みでマス5種、カード3種、出自2種まで広げる。",
      "test/contentで各効果を呼び出し、変更前後の値を記録して久米へ使い方を渡す。共有型未合意なら仕様表と仮の単体確認まで進める。"
    ],
    "dependencies": [
      {
        "id": "w01-kume",
        "kind": "integration"
      }
    ],
    "evidence": [
      "仕様表：test/content/README.md（マス5種、カード候補6種のうちw01で3種、出自2種、【仮】の数値、久米への確認点7件）。",
      "2026-12-04 Windows・Temurin 21.0.12、javac --release 8 -encoding UTF-8 で test/content を全件コンパイルし、java -cp \u003c出力先> content.ContentCheck resources/souri/data/trivia.txt を実行。演説マスを共通の型Squareから呼び権力10→13（+3）を確認（コミット419524f）。",
      "同じ実行で、マス5種（演説+3・支援者資金+5・委員会+出目・本会議 与党権力+5／野党資金+3・メディア出目4〜6で+4／1〜3で-2）、出自2種（市民活動家：演説2倍・支援者半分、官僚出身：委員会2倍・メディア半分）、カード3種（組織票・強行採決・週刊誌スクープ）の成功例と使用不可例、まめちしき10件の読込と読込失敗時の継続の計30件がすべて通りOK（コミット285a8fd）。",
      "未確認：IEDでは未実行。test/content/check.sh はこのPCのサンドボックスでGit Bashが起動できず未実行（同じjavac/javaコマンドを直接実行）。共有型（Politician・GameModel・GameEvent）とは未結合。",
      "PR #7（下書き・確認待ち）：https://github.com/yugakume/media-joho-programing/pull/7 。PR先はPR #1未取り込みのためcodex/team-weekly-workflow。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "共有型が未合意のため、test/content の仮の型（KariPlayer・Effect）で確認している。src/souri/model への移動は久米の共有型PRと合意待ち。",
    "nextAction": "久米にtest/content/README.mdの確認点（効果を返す方式、マスの引数、仮の数値、マイナス値、使用不可時、まめちしき文）を相談する。合意後にSquare・Card・Backgroundと子クラスをsrc/souri/model以下へ移し、Politicianで同じ確認を再実行する。藤代にPR #7のレビューを依頼する（藤代はまだリポジトリの共同編集者に入っておらず、GitHub上でレビュアー指定できない）。",
    "handoff": "久米へ：マス・カードは議員を書き換えずEffect（権力・資金・当選判定の増減、相手へかどうか、まめちしきID）を返す案。Square.onLanded(議員, 出目1〜6)、Card.canUse(使う人, 対象)→falseなら何も変えない、Card.play(使う人, 対象)→Effect。出自の倍率はSquare内でBackground.adjustが適用済み。藤代へ：表示名はgetName()、まめちしきはresources/souri/data/trivia.txt（UTF-8、ID・見出し・説明のタブ区切り）。w02でカード残り3種（応援演説・予算配分・裏金の誘惑）を作る。",
    "updatedAt": "2026-12-04",
    "label": "マス5種・カード3種・出自2種",
    "deliverable": "Square・Card・Backgroundの契約と子クラス、効果一覧、数値の確認用main。",
    "acceptance": "5種・3種・2種を共通の型から呼び出せ、権力・資金の変化を記録できる。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w01-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w01-kaneko。週：2026-12-04〜2026-12-10（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：同じAPI仕様で3人の成果物をビルドし、GUIなしで4人×3ターンの1期を進める。IEDで日本語JARを起動する。\n今回の成果物：Square・Card・Backgroundの契約と子クラス、効果一覧、数値の確認用main。\n具体的な手順：\n1. 最初の5マス・6カードを一覧にし、効果・使用条件・資金や権力の変化を決める。\n2. 合意したSquare型から演説マスを呼び、権力+3を確認する。同じ仕組みでマス5種、カード3種、出自2種まで広げる。\n3. test/contentで各効果を呼び出し、変更前後の値を記録して久米へ使い方を渡す。共有型未合意なら仕様表と仮の単体確認まで進める。\n完了条件：5種・3種・2種を共通の型から呼び出せ、権力・資金の変化を記録できる。\n依存：w01-kume（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w01。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w02-kaneko",
    "weekId": "w02",
    "status": "確認待ち",
    "steps": [
      "既存3カードの使用条件と効果を確認し、合計6種類以上へ増やす。",
      "役職の当選回数条件・権力・使用可能なカードをPost系のデータとして整理する。",
      "使用成功と使用不可の両方をtest/contentで確認し、使用不可なら手札・資金が減らない記録を残す。"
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
      "仕様表：test/content/README.md（カード6種、役職Post系7種、w02追加の久米確認点2件）。",
      "2026-12-11 Windows・Temurin 21.0.12、javac --release 8 -encoding UTF-8 で test/content を全件コンパイルし、java -cp \u003c出力先> content.ContentCheck resources/souri/data/trivia.txt を実行。コミット49e2ccf。",
      "カード計6種（組織票・強行採決・週刊誌スクープ・応援演説・予算配分・裏金の誘惑）、役職7種（Post系）、疑惑マーク（SlushSuspicion）、まめちしき15件を確認。手札経由（playFromHand）で別党への応援演説、ヒラ議員や資金不足の予算配分が使用不可になり、手札枚数・資金・権力が変わらないことも含め全46件が通りOK。",
      "未確認：IED・test/content/check.sh は未実行（同じjavac/javaコマンドを直接実行）。共有型（Politician・GameModel・GameEvent）とは未結合。",
      "PR #8（下書き・確認待ち）：https://github.com/yugakume/media-joho-programing/pull/8 。PR先はwork/kaneko/w01（PR #7取り込み後に既定ブランチへ付け替え）。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "w01の共有型（Politician・GameModel・GameEvent）が未合意、かつ12/11は他メンバー不在のため、work/kaneko/w01から分岐した仮の型で確認している。src/souri/modelへの統合は久米の共有型PR・合意待ち。",
    "nextAction": "久米にtest/content/README.mdの確認点（w01の7件＋w02の2件：応援演説の見返り資金・予算配分の数値、2人に効くEffect、幹事長の予算配分可否）を相談する。合意後にsrc/souri/model以下へ移し、藤代にレビューを依頼する。",
    "handoff": "久米へ：Post7種（getRequiredWins, powerPerTerm, isMinisterOrAbove, isPrimeMinister）とSuspicion（SlushSuspicion）を追加。応援演説のように自分と相手の両方に効くEffect（powerDelta等＋targetPowerDelta等、addedSuspicion）の案をtest/content/Effect.javaに実装。藤代へ：カード6種の表示名・使用可否と、役職7種の表示名・特殊能力説明がそろった。PR #7取り込み後に本ブランチの成果も合わせて統合する。",
    "updatedAt": "2026-12-11",
    "label": "カード6種・役職データ",
    "deliverable": "カードを計6種類以上に増やし、使用条件・対象・効果を確認。役職の条件と加点をデータ化。",
    "acceptance": "6種の成功例と使用不可例を記録し、使用不可なら手札・資金が変わらない。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w02-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w02-kaneko。週：2026-12-11〜2026-12-17（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：GUIでサイコロ→移動→マス効果→次の人が4人で回り、1期が終了する。\n今回の成果物：カードを計6種類以上に増やし、使用条件・対象・効果を確認。役職の条件と加点をデータ化。\n具体的な手順：\n1. 既存3カードの使用条件と効果を確認し、合計6種類以上へ増やす。\n2. 役職の当選回数条件・権力・使用可能なカードをPost系のデータとして整理する。\n3. 使用成功と使用不可の両方をtest/contentで確認し、使用不可なら手札・資金が減らない記録を残す。\n完了条件：6種の成功例と使用不可例を記録し、使用不可なら手札・資金が変わらない。\n依存：w01-kume（結合前に確認）, w01-kaneko（結合前に確認）, w01-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w02。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w03-kaneko",
    "weekId": "w03",
    "status": "確認待ち",
    "steps": [
      "出自の選挙補正と役職の当選回数条件を、久米の期末処理から呼べる形で接続する。",
      "浪人・与党・野党・役職別のカード使用条件を確認する。",
      "条件の境界値の確認結果を残し、説明文と実際の効果が一致するか照合する。"
    ],
    "dependencies": [
      {
        "id": "w02-kaneko",
        "kind": "integration"
      }
    ],
    "evidence": [
      "仕様表：test/content/README.md（出自全6種、追加3カード＝計9種、浪人制限、久米への確認点10〜11番を追加）。",
      "2026-12-18 Windows・Temurin 21.0.12、javac --release 8 -encoding UTF-8 で test/content を全件コンパイルし、java -cp \u003c出力先> content.ContentCheck resources/souri/data/trivia.txt を実行。コミットe501a9a。",
      "出自全6種（選挙補正・初期補正・維持費含む）、役職7種のisEligible（当選回数・与野党・1位/2位・落選の境界値）、カード9種（解散・内閣不信任決議案・引き抜き追加）の浪人・役職・当選回数境界値、説明文と効果数値の照合、まめちしき22件の全75件が通りOK。",
      "未確認：IED・test/content/check.sh は未実行。久米の期末処理とは未結合（仮の型での確認）。",
      "PR #9（下書き・確認待ち）：https://github.com/yugakume/media-joho-programing/pull/9 。PR先はwork/kaneko/w02（PR #7・#8取り込み後に既定ブランチへ付け替え）。"
    ],
    "reviewedBy": null,
    "reviewedAt": null,
    "blocker": "w01・w02の共有型および期末処理が未結合のため、work/kaneko/w02から分岐した仮の型で境界値と照合を確認している。src/souri/modelへの統合・期末処理との接続は久米の実装合意待ち。",
    "nextAction": "久米にtest/content/README.mdの確認点10〜11番（浪人中のカード使用制限、出自6種の仮数値、Background.electionBonus・Post.isEligibleの接続形式）を相談し、合意後にsrc/souri/modelへ移して結合する。藤代にPRのレビューを依頼する。",
    "handoff": "久米へ：期末処理からBackground.electionBonus(electionNumber)、winPowerBonus()、termMaintenanceCost()と、Post.isEligible(wins, elected, ruling, topInParty)を呼べる形で用意した。藤代へ：カード9種・出自6種・役職7種すべてのgetDescription()とまめちしき22件がそろい、効果数値との照合も確認済み。",
    "updatedAt": "2026-12-18",
    "label": "出自・役職の接続",
    "deliverable": "出自補正、役職の条件と収入を進行に接続し、主要6カードとの整合を確認。",
    "acceptance": "浪人・与党・野党・役職条件を満たす場合／満たさない場合の結果を残す。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w03-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w03-kaneko。週：2026-12-18〜2026-12-24（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：1期終了後に総選挙→政権→役職→収支を処理し、次の期をGUIで開始できる。\n今回の成果物：出自補正、役職の条件と収入を進行に接続し、主要6カードとの整合を確認。\n具体的な手順：\n1. 出自の選挙補正と役職の当選回数条件を、久米の期末処理から呼べる形で接続する。\n2. 浪人・与党・野党・役職別のカード使用条件を確認する。\n3. 条件の境界値の確認結果を残し、説明文と実際の効果が一致するか照合する。\n完了条件：浪人・与党・野党・役職条件を満たす場合／満たさない場合の結果を残す。\n依存：w02-kaneko（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w03。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w04-kaneko",
    "weekId": "w04",
    "status": "未確認",
    "steps": [
      "カードまたはマスの効果・説明文を1つ照合する。",
      "修正候補と政治用語の説明方針を記録する。",
      "まめちしき20件の候補を一覧にし、内容の重複を確認する。"
    ],
    "dependencies": [
      {
        "id": "w03-kaneko",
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
    "label": "効果・説明文を1点整理",
    "deliverable": "カード／マスの効果または政治説明文を1件確認し、まめちしき20件の候補を整理。",
    "acceptance": "確認した効果・修正候補と、用語の説明方針を共有する。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w04-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w04-kaneko。週：2026-12-25〜2026-12-31（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：休暇中の低負荷枠。各自の担当を1点確認し、再現手順と休み明けの修正順を残す。\n今回の成果物：カード／マスの効果または政治説明文を1件確認し、まめちしき20件の候補を整理。\n具体的な手順：\n1. カードまたはマスの効果・説明文を1つ照合する。\n2. 修正候補と政治用語の説明方針を記録する。\n3. まめちしき20件の候補を一覧にし、内容の重複を確認する。\n完了条件：確認した効果・修正候補と、用語の説明方針を共有する。\n依存：w03-kaneko（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w04。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w05-kaneko",
    "weekId": "w05",
    "status": "未確認",
    "steps": [
      "実際に呼べるマス・カード・出自を数える。",
      "まめちしき20件の準備と読込・表示を確認する。",
      "不足する種類・説明文と残作業を記録し、次週の作業順を決める。"
    ],
    "dependencies": [
      {
        "id": "w04-kaneko",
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
    "label": "コンテンツの不足確認",
    "deliverable": "マス5種、カード6種、生まれガチャ、まめちしき20件の充足を棚卸し。",
    "acceptance": "実装済みの種類数と未確認・未実装の項目が区別されている。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w05-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w05-kaneko。週：2027-01-01〜2027-01-07（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：休暇中の低負荷枠。必須機能一覧の全項目に担当と状態を付け、1/14までの残作業を決める。\n今回の成果物：マス5種、カード6種、生まれガチャ、まめちしき20件の充足を棚卸し。\n具体的な手順：\n1. 実際に呼べるマス・カード・出自を数える。\n2. まめちしき20件の準備と読込・表示を確認する。\n3. 不足する種類・説明文と残作業を記録し、次週の作業順を決める。\n完了条件：実装済みの種類数と未確認・未実装の項目が区別されている。\n依存：w04-kaneko（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w05。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w06-kaneko",
    "weekId": "w06",
    "status": "未確認",
    "steps": [
      "マス5種以上・カード6種以上と出自の不足分を完成する。",
      "まめちしき20件以上をデータ化し、ゲーム内で表示できるよう藤代へ渡す。",
      "種類数、使用条件、効果、読込失敗時の扱いを確認して記録する。"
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
    "label": "必須コンテンツ完成",
    "deliverable": "マス5種以上・カード6種以上、出自、まめちしき20件以上を完成。",
    "acceptance": "実装の種類数と実行確認を残し、まめちしきをGUIで表示できる。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w06-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w06-kaneko。週：2027-01-08〜2027-01-14（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：requirements.md第11章の必須機能を全件確認し、15期を結果画面まで通しプレイする。\n今回の成果物：マス5種以上・カード6種以上、出自、まめちしき20件以上を完成。\n具体的な手順：\n1. マス5種以上・カード6種以上と出自の不足分を完成する。\n2. まめちしき20件以上をデータ化し、ゲーム内で表示できるよう藤代へ渡す。\n3. 種類数、使用条件、効果、読込失敗時の扱いを確認して記録する。\n完了条件：実装の種類数と実行確認を残し、まめちしきをGUIで表示できる。\n依存：w05-kume（結合前に確認）, w05-kaneko（結合前に確認）, w05-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w06。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w07-kaneko",
    "weekId": "w07",
    "status": "未確認",
    "steps": [
      "通しプレイで数値の問題を記録し、Balanceの変更案を久米へ渡す。",
      "操作マニュアルを作り、他の人が説明だけで操作できるか確認する。",
      "実コードの継承・ポリモーフィズムを示す担当スライドを作る。"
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
    "label": "説明・マニュアル・バランス",
    "deliverable": "担当の設計説明・操作マニュアル、通しプレイで判明した数値の調整。",
    "acceptance": "継承・ポリモーフィズムを実コードで説明し、操作マニュアルで第三者が遊べる。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w07-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w07-kaneko。週：2027-01-15〜2027-01-21（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：通しプレイ計3回、IEDで提出候補JARを確認し、7分±30秒のリハーサルを行う。\n今回の成果物：担当の設計説明・操作マニュアル、通しプレイで判明した数値の調整。\n具体的な手順：\n1. 通しプレイで数値の問題を記録し、Balanceの変更案を久米へ渡す。\n2. 操作マニュアルを作り、他の人が説明だけで操作できるか確認する。\n3. 実コードの継承・ポリモーフィズムを示す担当スライドを作る。\n完了条件：継承・ポリモーフィズムを実コードで説明し、操作マニュアルで第三者が遊べる。\n依存：w06-kume（結合前に確認）, w06-kaneko（結合前に確認）, w06-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w07。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w08-kaneko",
    "weekId": "w08",
    "status": "未確認",
    "steps": [
      "提出候補のマス・カード・出自のクラスと説明を対応させる。",
      "自分のプログラム説明と操作マニュアルの初稿を作り、文責を明記する。",
      "感想と実行例を追加し、他の人に不足点の確認を依頼する。"
    ],
    "dependencies": [
      {
        "id": "w07-kaneko",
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
    "label": "中身の説明・マニュアル初稿",
    "deliverable": "マス・カード・出自の説明、操作マニュアル、感想。",
    "acceptance": "文責と確認可能な実行例があり、主要操作が説明されている。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w08-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w08-kaneko。週：2027-01-22〜2027-01-28（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：発表日確定に合わせて発表準備を維持し、3人全員が担当説明と感想の初稿を用意する。\n今回の成果物：マス・カード・出自の説明、操作マニュアル、感想。\n具体的な手順：\n1. 提出候補のマス・カード・出自のクラスと説明を対応させる。\n2. 自分のプログラム説明と操作マニュアルの初稿を作り、文責を明記する。\n3. 感想と実行例を追加し、他の人に不足点の確認を依頼する。\n完了条件：文責と確認可能な実行例があり、主要操作が説明されている。\n依存：w07-kaneko（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w08。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w09-kaneko",
    "weekId": "w09",
    "status": "未確認",
    "steps": [
      "久米の説明を読んで疑問点と誤記を記録する。",
      "自分の説明と操作マニュアルを実装に照らして修正する。",
      "指摘・対応・未解決を記録して久米へ返す。"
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
    "label": "ロジック説明の相互確認",
    "deliverable": "久米の説明を読み、カード等の自分の説明と操作マニュアルを修正。",
    "acceptance": "指摘・対応・未解決が記録されている。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w09-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w09-kaneko。週：2027-01-29〜2027-02-04（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：3人分の初稿・考察・付録を統合し、見出し・文責・図・ページ番号のそろったPDFを作る。\n今回の成果物：久米の説明を読み、カード等の自分の説明と操作マニュアルを修正。\n具体的な手順：\n1. 久米の説明を読んで疑問点と誤記を記録する。\n2. 自分の説明と操作マニュアルを実装に照らして修正する。\n3. 指摘・対応・未解決を記録して久米へ返す。\n完了条件：指摘・対応・未解決が記録されている。\n依存：w08-kume（結合前に確認）, w08-kaneko（結合前に確認）, w08-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w09。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w10-kaneko",
    "weekId": "w10",
    "status": "未確認",
    "steps": [
      "操作マニュアルを他の人に読んでもらい、実機を操作してもらう。",
      "政治用語、カード条件、効果の説明をPDFと照合する。",
      "食い違いを修正して最終候補で再確認する。"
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
    "label": "ルール・説明の最終確認",
    "deliverable": "操作マニュアル、政治用語、効果の説明をPDFと実機で照合。",
    "acceptance": "他の人が説明どおり操作し、食い違いを修正した記録がある。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w10-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w10-kaneko。週：2027-02-05〜2027-02-11（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：3人でPDFを読み合わせ、クリーン環境でJARを再確認。重大な未解決事項をなくす。\n今回の成果物：操作マニュアル、政治用語、効果の説明をPDFと実機で照合。\n具体的な手順：\n1. 操作マニュアルを他の人に読んでもらい、実機を操作してもらう。\n2. 政治用語、カード条件、効果の説明をPDFと照合する。\n3. 食い違いを修正して最終候補で再確認する。\n完了条件：他の人が説明どおり操作し、食い違いを修正した記録がある。\n依存：w09-kume（結合前に確認）, w09-kaneko（結合前に確認）, w09-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w10。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  },
  {
    "id": "w11-kaneko",
    "weekId": "w11",
    "status": "未確認",
    "steps": [
      "指定の提出先から提出されたPDFを開く。",
      "担当説明・文責・付録・図の可読性と最終候補との一致を確認する。",
      "確認結果と版を記録し、間違いがあれば久米へ伝える。"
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
    "label": "提出PDFの確認",
    "deliverable": "提出されたPDFを開き、担当説明・文責・付録を確認。",
    "acceptance": "提出前の最終版と一致し、ページ・図が読めることを記録する。",
    "owner": "kaneko",
    "prompt": "私は金子です。https://github.com/yugakume/media-joho-programing の w11-kaneko を進めてください。\nAGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。\n対象：planning/tasks/kaneko.json の w11-kaneko。週：2027-02-12〜2027-02-16（JST・仮日程）。\n担当：マス・カード・出自・説明データ。マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。\n今週の全体ゴール：2/13を内部提出目標にPDFとJARを提出し、受領を確認。正式期限は2/16 23:59 JST。\n今回の成果物：提出されたPDFを開き、担当説明・文責・付録を確認。\n具体的な手順：\n1. 指定の提出先から提出されたPDFを開く。\n2. 担当説明・文責・付録・図の可読性と最終候補との一致を確認する。\n3. 確認結果と版を記録し、間違いがあれば久米へ伝える。\n完了条件：提出前の最終版と一致し、ページ・図が読めることを記録する。\n依存：w10-kume（結合前に確認）, w10-kaneko（結合前に確認）, w10-fujishiro（結合前に確認）\nまず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。\nブランチ名の目安：work/kaneko/w11。既存ブランチに途中の作業があれば保護して継続してください。\n担当領域：src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz、src/souri/model/card/、src/souri/model/square/、src/souri/model/background/、src/souri/model/post/、src/souri/model/suspicion/、resources/souri/data/、test/content/、docs/report/kaneko.md、planning/tasks/kaneko.json、planning/generated/kaneko.js\n共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。\n実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。\n終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner kaneko と python3 scripts/planning.py check を実行してください。\n自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、藤代さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。\n授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。\nこの授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。\n着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。"
  }
];
