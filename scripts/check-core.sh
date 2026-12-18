#!/bin/sh
# 担当：久米。Model（src/souri/model）を Java 8 相当でコンパイルし、GUI なしの確認 test/core/CoreCheck を実行する。
# AI利用：Claude Code で作成（TA確認済み 2026-12-18）
# 使い方: sh scripts/check-core.sh /tmp/souri-core
set -eu
cd "$(dirname "$0")/.."
out="${1:?使い方: sh scripts/check-core.sh /tmp/souri-core}"
rm -rf "$out/classes"
mkdir -p "$out/classes"
javac --release 8 -encoding UTF-8 -Xlint:all -Xlint:-options -d "$out/classes" src/souri/model/*.java test/core/CoreCheck.java
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "$out/classes" core.CoreCheck
