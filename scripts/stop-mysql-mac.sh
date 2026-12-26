#!/usr/bin/env bash
set -euo pipefail
BIN="${MYSQL_BIN:-/opt/homebrew/opt/mysql@8.4/bin}"
BASE="$HOME/.online-shopping-mysql"
if [[ -f "$BASE/root-client.cnf" && -S "$BASE/mysql.sock" ]]; then
  "$BIN/mysqladmin" --defaults-file="$BASE/root-client.cnf" --socket="$BASE/mysql.sock" shutdown
  echo "Project MySQL stopped. Database files were preserved."
else
  echo "No project-only MySQL socket or credentials found."
fi
