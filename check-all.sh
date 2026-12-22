#!/usr/bin/env bash
# 一键编译全部题目骨架，确认 69 题都没有语法问题（需要 JDK 8+，javac 在 PATH 里）
# 用法： ./check-all.sh            编译全部
#        ./check-all.sh 01-singleton  只编译某个模式

set -u
cd "$(dirname "$0")"
ROOT="$(pwd)"
FILTER="${1:-}"

ok=0
fail=0
failed_list=""

while IFS= read -r dir; do
  case "$dir" in
    *"$FILTER"*) ;;
    *) continue ;;
  esac
  out="$(mktemp -d)"
  if ( cd "$dir" && javac -encoding UTF-8 -d "$out" $(find src -name '*.java' 2>/dev/null) ) > "$out/log" 2>&1; then
    ok=$((ok + 1))
  else
    fail=$((fail + 1))
    failed_list="$failed_list\n  - ${dir#$ROOT/}"
    head -8 "$out/log"
  fi
  rm -rf "$out"
done < <(find . -mindepth 3 -maxdepth 3 -type d -name src -printf '%h\n' 2>/dev/null || find . -mindepth 3 -maxdepth 3 -type d -name src)

echo "----------------------------------------"
echo "编译通过：$ok 题    失败：$fail 题"
if [ "$fail" -gt 0 ]; then
  printf "失败清单：$failed_list\n"
  exit 1
fi
echo "所有骨架编译通过，可以开始做题了。"
