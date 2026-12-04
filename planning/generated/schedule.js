window.TEAM_PLAN = {
  "version": 1,
  "asOf": "2026-12-04",
  "timezone": "Asia/Tokyo",
  "members": [
    "久米",
    "金子",
    "藤代"
  ],
  "assumptions": "担当確定：久米＝進行・結合、金子＝マス・カード、藤代＝画面・操作。金曜開始の7日区切りは管理用で、授業日を示さない。締切は2027-02-16 23:59 JST。発表日は確認待ち。進捗は未確認。",
  "weeks": [
    {
      "id": "w01",
      "start": "2026-12-04",
      "end": "2026-12-10",
      "title": "骨組みをそろえる",
      "goal": "同じAPI仕様で3人の成果物をビルドし、GUIなしで4人×3ターンの1期を進める。IEDで日本語JARを起動する。"
    },
    {
      "id": "w02",
      "start": "2026-12-11",
      "end": "2026-12-17",
      "title": "画面から1期遊ぶ",
      "goal": "12月18日の授業に向け、GUIでサイコロ・移動・マス効果・手番交代が通り、4人で基本の1期を遊べる試遊版を用意する。"
    },
    {
      "id": "w03",
      "start": "2026-12-18",
      "end": "2026-12-24",
      "title": "選挙から次の期へ",
      "goal": "12月18日の授業で4人が基本の1期を試遊。以降は見つかったバグ修正と調整を優先し、未実装の必須機能も埋める。"
    },
    {
      "id": "w04",
      "start": "2026-12-25",
      "end": "2026-12-31",
      "title": "年末・不具合を整理",
      "goal": "休暇中の低負荷枠。各自の担当を1点確認し、再現手順と休み明けの修正順を残す。"
    },
    {
      "id": "w05",
      "start": "2027-01-01",
      "end": "2027-01-07",
      "title": "年始・必須の残りを洗い出す",
      "goal": "休暇中の低負荷枠。必須機能一覧の全項目に担当と状態を付け、1/14までの残作業を決める。"
    },
    {
      "id": "w06",
      "start": "2027-01-08",
      "end": "2027-01-14",
      "title": "必須機能を完成",
      "goal": "requirements.md第11章の必須機能を全件確認し、15期を結果画面まで通しプレイする。"
    },
    {
      "id": "w07",
      "start": "2027-01-15",
      "end": "2027-01-21",
      "title": "提出候補・発表準備",
      "goal": "通しプレイ計3回、IEDで提出候補JARを確認し、7分±30秒のリハーサルを行う。"
    },
    {
      "id": "w08",
      "start": "2027-01-22",
      "end": "2027-01-28",
      "title": "発表対応・各自の初稿",
      "goal": "発表日確定に合わせて発表準備を維持し、3人全員が担当説明と感想の初稿を用意する。"
    },
    {
      "id": "w09",
      "start": "2027-01-29",
      "end": "2027-02-04",
      "title": "レポートを1冊にする",
      "goal": "3人分の初稿・考察・付録を統合し、見出し・文責・図・ページ番号のそろったPDFを作る。"
    },
    {
      "id": "w10",
      "start": "2027-02-05",
      "end": "2027-02-11",
      "title": "提出前の総点検",
      "goal": "3人でPDFを読み合わせ、クリーン環境でJARを再確認。重大な未解決事項をなくす。"
    },
    {
      "id": "w11",
      "start": "2027-02-12",
      "end": "2027-02-16",
      "title": "2/13に提出・受領確認",
      "goal": "2/13を内部提出目標にPDFとJARを提出し、受領を確認。正式期限は2/16 23:59 JST。"
    }
  ],
  "team": {
    "repository": "https://github.com/yugakume/media-joho-programing",
    "integrationBranch": "claude/friendly-cori-o1slob",
    "integrationBranchNote": "作成時の既定ブランチ。作業開始時にGitHubの最新の既定ブランチを確認する。",
    "members": [
      {
        "id": "kume",
        "name": "久米",
        "role": "進行・共有API・結合",
        "reviewer": "kaneko",
        "paths": [
          "src/souri/model/ の進行・共有型（Square/Card/Background/Post/Suspicion/Trivia/Quiz以外）",
          "build.sh",
          "jar.sh",
          "test/core/",
          "docs/report/kume.md",
          "planning/tasks/kume.json",
          "planning/generated/kume.js"
        ],
        "boundary": "GameModel・手番・選挙・政権・役職決定・収支・乱数・抽選を担当。効果の子クラスと画面を勝手に変えない。"
      },
      {
        "id": "kaneko",
        "name": "金子",
        "role": "マス・カード・出自・説明データ",
        "reviewer": "fujishiro",
        "paths": [
          "src/souri/model/ のSquare/Card/Background/Post/Suspicion/Trivia/Quiz",
          "src/souri/model/card/",
          "src/souri/model/square/",
          "src/souri/model/background/",
          "src/souri/model/post/",
          "src/souri/model/suspicion/",
          "resources/souri/data/",
          "test/content/",
          "docs/report/kaneko.md",
          "planning/tasks/kaneko.json",
          "planning/generated/kaneko.js"
        ],
        "boundary": "マス・カード等の効果とデータを担当。役職データは金子、決定処理は久米。Balanceの値や共有型変更は久米へ提案する。"
      },
      {
        "id": "fujishiro",
        "name": "藤代",
        "role": "画面・入力・IED動作確認",
        "reviewer": "kume",
        "paths": [
          "src/souri/Main.java",
          "src/souri/view/",
          "src/souri/controller/",
          "test/ui/",
          "docs/report/fujishiro.md",
          "planning/tasks/fujishiro.json",
          "planning/generated/fujishiro.js"
        ],
        "boundary": "Swingの画面とControllerを担当。ゲーム計算はModelへ依頼し、ModelへSwing依存を入れない。"
      }
    ]
  }
};
