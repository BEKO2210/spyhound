#!/usr/bin/env bash
# Self-test for ci-gradle.sh: a fake ./gradlew prints a scripted answer per attempt, the test checks how often
# Gradle ran and with which exit code the script ended.
#
#   scripts/test_ci_gradle.sh
set -uo pipefail

script="$(cd "$(dirname "$0")" && pwd)/ci-gradle.sh"
failures=0

PLUGIN="Plugin [id: 'org.jetbrains.kotlin.plugin.compose', version: '2.4.10', apply: false] was not found in any of the following sources:"
TOO_MANY="Could not GET 'https://repo.maven.apache.org/x.pom'. Received status code 429 from server: Too Many Requests"
COMPILE="e: Unresolved reference 'foo'"

# run_case NAME EXPECTED_RUNS EXPECTED_STATUS ANSWER... (one answer per attempt; "ok" exits 0)
run_case() {
  local name=$1 want_runs=$2 want_status=$3
  shift 3
  local dir
  dir=$(mktemp -d)
  local i=1
  for answer in "$@"; do printf '%s\n' "$answer" > "$dir/answer$i"; i=$((i + 1)); done
  cat > "$dir/gradlew" <<'EOF'
#!/usr/bin/env bash
n=$(( $(cat runs 2>/dev/null || echo 0) + 1 ))
echo "$n" > runs
answer=$(cat "answer$n" 2>/dev/null || echo ok)
[ "$answer" = ok ] && { echo "BUILD SUCCESSFUL"; exit 0; }
echo "$answer"
echo "BUILD FAILED"
exit 1
EOF
  chmod +x "$dir/gradlew"
  (cd "$dir" && CI_GRADLE_WAIT_UNIT=0 "$script" :app:test > out.log 2>&1)
  local status=$?
  local runs
  runs=$(cat "$dir/runs")
  if [ "$runs" = "$want_runs" ] && [ "$status" = "$want_status" ]; then
    echo "ok   $name (runs=$runs, status=$status)"
  else
    echo "FAIL $name: runs=$runs (want $want_runs), status=$status (want $want_status)"
    failures=$((failures + 1))
  fi
  rm -rf "$dir"
}

run_case "success at once"                     1 0 ok
run_case "compile error fails at once"         1 1 "$COMPILE"
run_case "plugin not found once, then green"   2 0 "$PLUGIN" ok
run_case "plugin not found twice, then green"  3 0 "$PLUGIN" "$PLUGIN" ok
run_case "plugin typo stays red after 3 runs"  3 1 "$PLUGIN" "$PLUGIN" "$PLUGIN" "$PLUGIN"
run_case "429 three times, then green"         4 0 "$TOO_MANY" "$TOO_MANY" "$TOO_MANY" ok
run_case "429 four times stays red"            4 1 "$TOO_MANY" "$TOO_MANY" "$TOO_MANY" "$TOO_MANY"
run_case "plugin then compile error stops"     2 1 "$PLUGIN" "$COMPILE"

[ "$failures" -eq 0 ] && echo "all passed" || { echo "$failures failed"; exit 1; }
