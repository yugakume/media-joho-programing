#!/bin/sh
# 担当：金子。マス・カード・出自の仮の単体確認。使い方: sh test/content/check.sh /tmp/souri-content
set -eu
cd "$(dirname "$0")/../.."
out="${1:?使い方: sh test/content/check.sh /tmp/souri-content}"
mkdir -p "$out"
javac --release 8 -Xlint:-options -encoding UTF-8 -d "$out" test/content/*.java
java -cp "$out" content.ContentCheck resources/souri/data/trivia.txt
