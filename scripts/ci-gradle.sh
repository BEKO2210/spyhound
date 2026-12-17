#!/usr/bin/env bash
# Runs Gradle for CI and tries again when the failure came from the package servers, not from the build itself:
#   - HTTP 429 from Maven Central (shared runner address throttled): up to 3 more attempts.
#   - A Gradle plugin "was not found in any of the following sources": the plugin portal sometimes answers empty
#     for a moment (seen in CI run 46990679389, green on the second try). Up to 2 more attempts, so a real typo
#     in a plugin version still fails after a short while.
# A real test or compile failure fails at once.
#
#   scripts/ci-gradle.sh :app:assembleRelease
#
# CI_GRADLE_WAIT_UNIT (seconds, default 45) scales the pause between attempts; the self-test sets it to 0.
set -uo pipefail

unit=${CI_GRADLE_WAIT_UNIT:-45}
log=$(mktemp)
trap 'rm -f "$log"' EXIT
retries_429=0
retries_plugin=0

for attempt in 1 2 3 4; do
  ./gradlew --no-daemon "$@" 2>&1 | tee "$log"
  status=${PIPESTATUS[0]}
  [ "$status" -eq 0 ] && exit 0

  if grep -qE 'status code 429|Too Many Requests' "$log"; then
    retries_429=$((retries_429 + 1))
    [ "$retries_429" -gt 3 ] && exit "$status"
    reason="Package server answered 429"
  elif grep -qE "Plugin \[id: '[^']+'.*\] was not found in any of the following sources" "$log"; then
    retries_plugin=$((retries_plugin + 1))
    [ "$retries_plugin" -gt 2 ] && exit "$status"
    reason="Gradle plugin was not found"
  else
    exit "$status"
  fi

  wait=$((attempt * unit))
  echo "::warning::$reason (attempt $attempt). Waiting ${wait}s and trying again."
  sleep "$wait"
done
exit "$status"
