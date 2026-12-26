#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
ROOT="$(pwd)"
for pidfile in .run/*.pid; do
  [[ -f "$pidfile" ]] || continue
  pid="$(cat "$pidfile")"
  if kill -0 "$pid" 2>/dev/null && ps -p "$pid" -o command= | grep -F "$ROOT" >/dev/null; then
    kill -TERM "$pid"
    echo "Stopped $(basename "$pidfile" .pid)"
  fi
  rm -f "$pidfile"
done
