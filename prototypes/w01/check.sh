#!/bin/sh
set -eu
cd "$(dirname "$0")"
out="${1:?使い方: sh prototypes/w01/check.sh /tmp/souri-w01}"
mkdir -p "$out/classes"
javac --release 8 -encoding UTF-8 -d "$out/classes" TurnCheck.java SwingCheck.java
java -cp "$out/classes" TurnCheck
jar cfe "$out/swing-check.jar" SwingCheck -C "$out/classes" SwingCheck.class
java -Djava.awt.headless=true -jar "$out/swing-check.jar" --smoke
