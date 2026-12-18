# 技術要件定義書（v0.1）『総理大臣を目指せ！』

- 対応するゲーム仕様：[requirements.md](requirements.md) v0.4
- 版：v0.1（2026-11-27 たたき台）

---

## 1. 前提（課題の条件から決まること）

| 項目 | 決定 | 理由 |
|---|---|---|
| 言語 | Java | 課題の条件 |
| GUI | Swing / AWT のみ | 授業の範囲。外部ライブラリは使わない |
| 外部ライブラリ | **使わない**（JUnit も提出物には含めない） | 課題の条件（メンバー以外が書いたコードは使わない） |
| 外部の素材 | 使わない。画像は `Graphics` で描くか自作する | 同上 |
| 提出 | JAR（`.java` と `.class` を含む）＋レポート PDF | 第12回の資料 |
| 動作確認 | **IED の UNIX 環境で `java -jar` で動くこと** | 第12回の資料。最重要 |

---

## 2. 開発環境

| 項目 | 決定 |
|---|---|
| Java のバージョン | **IED の Java に合わせる**（第8回の作業時に `java -version` で確認して記入：`____`）。新しい文法（record、switch 式など）は、IED のバージョンで使えるか確認してから使う |
| コンパイル | `javac -encoding UTF-8`（日本語のコメントと文字列のため） |
| ビルド | Maven や Gradle は使わない。`build.sh`（コンパイル）と `jar.sh`（JAR 作成）を用意する |
| エディタ | 各自自由（VS Code、Eclipse など）。ただし文字コードは **UTF-8**、改行は **LF** に統一 |
| コードの共有 | GitHub の Private リポジトリ（このリポジトリ）。3人を招待する |

---

## 3. ディレクトリ構成

```
media-joho-programing/
├── materials/            授業資料
├── docs/                 要件定義・計画・レポートの下書き
├── src/
│   └── souri/
│       ├── Main.java             起動するクラス（main がある）
│       ├── model/                Model（①②）画面のことを一切知らない
│       │   ├── card/             カード（②）
│       │   ├── square/           マス（②）
│       │   ├── background/       出自（②）
│       │   ├── post/             役職（②）
│       │   └── suspicion/        疑惑マーク（②）
│       ├── view/                 View（③）
│       └── controller/           Controller（③）
├── resources/
│   └── souri/data/       まめちしき・クイズのテキストファイル（②）
├── test/                 動作確認用の main（JAR には入れない）
├── build.sh
└── jar.sh
```

- **パッケージを M・V・C で分ける**。レポートのクラス図で MVC を示しやすくなり、担当ごとに触るフォルダが分かれるので、Git での衝突も減る
- JAR の起動クラス：`Main-Class: souri.Main`

---

## 4. MVC と、担当どうしの約束（インタフェース）

**最初に決めて、途中で変えるときは3人で合意する。** これが決まれば、3人が同時に作業を始められる。

> 2026-12-18：下の表は当初の案。**実装済みの確定形は [contracts.md「12/18の共有API」](contracts.md)** を正とする（主な違い：`playCard(手札番号, 相手番号)`、`setElectionFund(playerIndex, amount)`、期末は `resolveTermEnd()`→`startNextTerm()`、`onDiceRolled(who, value)`、マスは `onLanded(PoliticianInfo, roll)` が `Effect` を返す、中身は `GameContent`／`PostCatalog` で差し込む）。

### 4.1 Model が外に見せる操作（`GameModel` の public メソッド）
| メソッド（案） | 呼ぶ人 | 内容 |
|---|---|---|
| `startGame(GameSettings s)` | Controller | 人数、名前、期数、表示モードを受け取って開始 |
| `drawBackground(int playerIndex)` | Controller | 生まれガチャを引く |
| `rollDice()` | Controller | サイコロを振って移動し、マスの効果を起こす |
| `playCard(Card c, Politician target)` | Controller | カードを使う（対象がなければ null） |
| `setElectionFund(int amount)` | Controller | 期末に選挙資金を決める |
| `endTurn()` | Controller | 次の人へ |
| `getPlayers()` / `getCurrentPlayer()` / `getBoard()` / `getTerm()` / `getMaxTerm()` | View | 画面を描くための情報を取り出す |
| `addGameListener(GameListener l)` | View | 通知を受け取る登録 |

### 4.2 Model から View への通知（自作インタフェース `GameListener`）
| メソッド（案） | いつ |
|---|---|
| `onStateChanged()` | 数値が変わったとき（画面を描き直す） |
| `onDiceRolled(int value)` | サイコロを振ったとき（演出） |
| `onMoved(Politician p, int from, int to)` | コマが動いたとき（演出） |
| `onEvent(GameEvent e)` | マスやカードの効果が起きたとき（ダイアログとまめちしき） |
| `onTermEnded(TermResult r)` | 期末（選挙結果、政権、役職） |
| `onGameOver(GameResult r)` | ゲーム終了（ランキング、称号） |

- `java.util.Observer` / `Observable` は Java 9 以降で非推奨のため使わない
- Model は Swing のクラス（`JPanel` など）を **import しない**。これを守れば MVC になっている、と説明できる

### 4.3 Model の内部での約束（①と②の間）
| 抽象クラス・インタフェース | 子クラスが実装するもの | 担当 |
|---|---|---|
| `Square`（マス） | `onLanded(Politician p, GameModel m)` が `GameEvent` を返す | ② |
| `Card`（カード） | `canUse(...)`、`play(...)`、`getName(mode)`、`getDescription(mode)` | ② |
| `Background`（出自） | 初期値、選挙ボーナス、各マスの倍率 | ② |
| `Post`（役職） | 1期あたりの権力、必要な当選回数、使えるカード | ② |
| `Suspicion`（疑惑マーク） | 発覚率、捜査を受けたときの発覚率、罰 | ② |
| `Counterable`（インタフェース） | カウンターできるカードが実装 | ② |
| `Targeted`（インタフェース） | 相手を指定するカードが実装 | ② |

---

## 5. 非機能要件

| 項目 | 要件 |
|---|---|
| 画面サイズ | **1280 × 720 で固定**（プロジェクターでの発表に合わせる） |
| 日本語の表示 | IED の Linux で文字化けしないこと。フォントは論理フォント（`Dialog`、`SansSerif`）を使う。**第8回の時点で確認する**（最大のリスク） |
| アニメーション | `javax.swing.Timer` を使う（第6回）。`Thread.sleep` で画面を止めない |
| 応答 | ボタンを押してから0.5秒以内に画面が反応すること |
| 乱数 | `Dice` クラスにまとめる。**デモモードでは出目を固定できる**ようにする（発表でねらった展開を見せるため） |
| 数値の調整 | 権力や資金の数値は、すべて `Balance` クラスの定数にまとめる。テストプレイで調整しやすくする |
| データファイル | まめちしき・クイズはテキストファイルにし、`getClass().getResourceAsStream(...)` で読む（JAR の中でも読めるようにするため。第12回の資料） |
| 異常時 | データファイルが読めなくても、ゲームは止まらずに続けられること |

---

## 6. コーディング規約

| 項目 | ルール |
|---|---|
| 名前 | クラスは `UpperCamelCase`、メソッドと変数は `lowerCamelCase`、定数は `UPPER_SNAKE_CASE` |
| コメント | **クラスと public メソッドには、何をするかの説明を1〜2行書く**（レポートの付録「プログラムリスト」で必要なため） |
| 担当者 | 各ファイルの先頭に `// 担当：○○` を書く（レポートの「誰がどこを書いたか」の根拠になる） |
| 1ファイル | 1クラス |
| ひな形 | 授業のサンプルを使った部分には `// ※授業サンプル（第○回）を元にした` と書く（レポートで区別が必要なため） |

---

## 7. Git の運用

| 項目 | ルール |
|---|---|
| ブランチ | `main` は常に動く状態にする。作業は各自のブランチ（例：`kume/game-model`）で行う |
| 取り込み | Pull Request を作り、**ほかの1人が確認してから** `main` に入れる |
| コミット | 1つの変更ごとに小さくコミットする。メッセージは日本語でよい（例：「演説マスを追加」） |
| 衝突を防ぐ | 自分の担当パッケージ以外のファイルを直すときは、先に一声かける |
| 頻度 | 作業した日は必ず push する（作業報告とコミット履歴がそろうように） |

---

## 8. テストと動作確認

| 段階 | 方法 |
|---|---|
| Model 単体 | `test/` に、**GUI なしで** `GameModel` を動かす main を作り、文字だけで1期を回す（Model が画面から独立している証明にもなる） |
| 結合 | 毎回の授業の最後に `main` をビルドして、3人で1回通しプレイ |
| テストプレイ | 必須機能がそろったら、3人＋友人で通しプレイを3回以上。バランスを `Balance` で調整 |
| 提出前 | **IED で `java -jar` を実行して確認**（第12回の資料の手順どおり） |

---

## 9. リスクと対策

| リスク | 影響 | 対策 |
|---|---|---|
| IED で日本語が化ける／JAR が動かない | 提出できない | 第8回のうちに「日本語を表示するだけの JAR」を IED で動かして確認する |
| 結合が遅れる | 発表に間に合わない | 4章の約束を最初に決める。結合は毎回の授業で少しずつ行う |
| 1人に作業が集中する | 評価で不利（各自の説明が必要） | 担当を決め、作業報告とコミットで進捗を見える化する |
| 機能を広げすぎる | 必須機能が未完成になる | 必須機能を1月中旬までに完成させてから、余裕のある機能に進む |
| 15期のプレイが長い | 発表のデモで見せきれない | デモモード（3期、出目固定）を用意する |
