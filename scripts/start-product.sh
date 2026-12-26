#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
if [[ "${1:-}" == "--demo" ]]; then
  export SPRING_PROFILES_ACTIVE=demo
else
  [[ -f .env.local ]] && source .env.local
  : "${DB_PASSWORD:?Run bash scripts/setup-mysql-mac.sh or supply your DB_PASSWORD first.}"
fi
export EUREKA_ENABLED=false
mvn -pl product-service spring-boot:run
