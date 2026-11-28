#!/usr/bin/env bash
# Runs Gradle for CI and tries again when the failure was the package server refusing the shared runner address
# (HTTP 429 from Maven Central), not the build itself. A real test or compile failure fails at once.
#
#   scripts/ci-gradle.sh :app:assembleRelease
set -uo pipefail

log=$(mktemp)
for attempt in 1 2 3 4; do
  ./gradlew --no-daemon "$@" 2>&1 | tee "$log"
  status=${PIPESTATUS[0]}
  [ "$status" -eq 0 ] && exit 0
  if ! grep -qE 'status code 429|Too Many Requests' "$log"; then
    exit "$status"
  fi
  [ "$attempt" -eq 4 ] && break
  wait=$((attempt * 45))
  echo "::warning::Package server answered 429 (attempt $attempt). Waiting ${wait}s and trying again."
  sleep "$wait"
done
exit 1
