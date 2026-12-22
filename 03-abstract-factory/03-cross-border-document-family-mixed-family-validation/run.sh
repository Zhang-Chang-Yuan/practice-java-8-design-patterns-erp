#!/usr/bin/env bash
# 编译并运行本题（需要 JDK 8+）
set -e
cd "$(dirname "$0")"
OUT=target/classes
rm -rf "$OUT"
mkdir -p "$OUT"
find src -name '*.java' > target/sources.txt
javac -encoding UTF-8 -d "$OUT" @target/sources.txt
java -cp "$OUT" erp.abstractfactory.p3.Demo
