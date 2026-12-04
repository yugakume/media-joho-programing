# 初回の動作確認

このフォルダは授業の確認用サンプル。提出用ゲームへの採用は授業のAI利用条件を確認してから判断する。

JDK 9以降の環境で、リポジトリのルートから実行する。

```sh
sh prototypes/w01/check.sh /tmp/souri-w01
java -jar /tmp/souri-w01/swing-check.jar
```

最初のコマンドで12ターンと期末を確認し、次に画面を開いて日本語・盤面・4人の状態・ボタンを確認する。画面は仮データでモデルとは未結合。IEDでは先に `java -version` を記録する。

生成したJARはJava 8互換。対応するGUI付きJavaをMac・Windowsに入れれば、同じ `java -jar` コマンドで確認できる。ビルド用のシェルスクリプトをWindowsで動かす場合はGit Bashなどを使う。日本語フォントと画面の可読性は各OSとIEDで実機確認する。
