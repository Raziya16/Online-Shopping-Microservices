#!/usr/bin/env bash
# Create/reuse an isolated MySQL 8.4 data directory for THIS project.
# It never changes the existing Oracle/MySQL or Homebrew default databases.
set -euo pipefail
umask 077
cd "$(dirname "$0")/.."
BIN="${MYSQL_BIN:-/opt/homebrew/opt/mysql@8.4/bin}"
BASE="$HOME/.online-shopping-mysql"
DATA="$BASE/data"
SOCKET="$BASE/mysql.sock"
PORT="${DB_PORT:-3307}"
ROOT_CNF="$BASE/root-client.cnf"
APP_PASSWORD_FILE="$BASE/app-password"
if [[ ! -x "$BIN/mysqld" ]]; then
  echo "Homebrew MySQL 8.4 not found at $BIN. Install mysql@8.4 or set MYSQL_BIN."
  exit 1
fi
mkdir -p "$BASE"
if [[ ! -d "$DATA/mysql" ]]; then
  mkdir -p "$DATA"
  if [[ -n "$(ls -A "$DATA")" ]]; then
    echo "Project data directory is not empty but not initialized. Stop; no files were removed: $DATA"
    exit 1
  fi
  echo "Initializing a NEW project-only MySQL database..."
  "$BIN/mysqld" --no-defaults --initialize-insecure --datadir="$DATA"
fi
if [[ ! -S "$SOCKET" ]] || ! "$BIN/mysqladmin" --no-defaults --socket="$SOCKET" ping >/dev/null 2>&1; then
  if command -v lsof >/dev/null && lsof -nP -iTCP:"$PORT" -sTCP:LISTEN >/dev/null 2>&1; then
    echo "Port $PORT is already occupied. Use DB_PORT=3310 bash scripts/setup-mysql-mac.sh"
    exit 1
  fi
  "$BIN/mysqld" --no-defaults --datadir="$DATA" --port="$PORT" --bind-address=127.0.0.1 --socket="$SOCKET" --mysqlx=OFF --pid-file="$BASE/mysql.pid" --log-error="$BASE/mysql.log" --daemonize
fi
if [[ ! -f "$ROOT_CNF" ]]; then
  ROOT_PASSWORD="$(openssl rand -hex 24)"
  # Only the fresh isolated socket is used, never the default MySQL socket.
  "$BIN/mysql" --no-defaults --socket="$SOCKET" -u root <<SQL
ALTER USER 'root'@'localhost' IDENTIFIED BY '$ROOT_PASSWORD';
SQL
  printf '[client]\nuser=root\npassword=%s\n' "$ROOT_PASSWORD" > "$ROOT_CNF"
fi
ACTUAL_PORT=$("$BIN/mysql" --defaults-file="$ROOT_CNF" --socket="$SOCKET" -N -e 'SELECT @@port;')
if [[ "$ACTUAL_PORT" != "$PORT" ]]; then
  echo "Project MySQL is already running on port $ACTUAL_PORT. Re-run with DB_PORT=$ACTUAL_PORT."
  exit 1
fi
if [[ ! -f "$APP_PASSWORD_FILE" ]]; then openssl rand -hex 24 > "$APP_PASSWORD_FILE"; fi
APP_PASSWORD="$(cat "$APP_PASSWORD_FILE")"
"$BIN/mysql" --defaults-file="$ROOT_CNF" --socket="$SOCKET" < database/schema.sql
"$BIN/mysql" --defaults-file="$ROOT_CNF" --socket="$SOCKET" <<SQL
CREATE USER IF NOT EXISTS 'shopping_app'@'localhost' IDENTIFIED BY '$APP_PASSWORD';
ALTER USER 'shopping_app'@'localhost' IDENTIFIED BY '$APP_PASSWORD';
CREATE USER IF NOT EXISTS 'shopping_app'@'127.0.0.1' IDENTIFIED BY '$APP_PASSWORD';
ALTER USER 'shopping_app'@'127.0.0.1' IDENTIFIED BY '$APP_PASSWORD';
GRANT ALL PRIVILEGES ON productdb.* TO 'shopping_app'@'localhost', 'shopping_app'@'127.0.0.1';
GRANT ALL PRIVILEGES ON userdb.* TO 'shopping_app'@'localhost', 'shopping_app'@'127.0.0.1';
GRANT ALL PRIVILEGES ON orderdb.* TO 'shopping_app'@'localhost', 'shopping_app'@'127.0.0.1';
GRANT ALL PRIVILEGES ON paymentdb.* TO 'shopping_app'@'localhost', 'shopping_app'@'127.0.0.1';
SQL
printf 'export DB_HOST=127.0.0.1\nexport DB_PORT=%s\nexport DB_USER=shopping_app\nexport DB_PASSWORD=%s\n' "$PORT" "$APP_PASSWORD" > .env.local
chmod 600 .env.local "$ROOT_CNF" "$APP_PASSWORD_FILE"
printf 'Project MySQL ready on port %s. Credentials saved privately in .env.local (do not share).\n' "$PORT"
"$BIN/mysql" --defaults-file="$ROOT_CNF" --socket="$SOCKET" -e 'SHOW DATABASES;'
