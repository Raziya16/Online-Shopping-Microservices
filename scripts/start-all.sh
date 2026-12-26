#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
ROOT="$(pwd)"
if [[ "${1:-}" == "--demo" ]]; then
  export SPRING_PROFILES_ACTIVE=demo
else
  [[ -f .env.local ]] && source .env.local
  : "${DB_PASSWORD:?Run bash scripts/setup-mysql-mac.sh or supply your DB_PASSWORD first.}"
fi
export EUREKA_ENABLED=true
mkdir -p .run
for pidfile in .run/*.pid; do
  [[ -f "$pidfile" ]] || continue
  pid=$(cat "$pidfile")
  if kill -0 "$pid" 2>/dev/null && ps -p "$pid" -o command= | grep -F "$ROOT" >/dev/null; then
    echo "A project service is already running. Run bash scripts/stop-all.sh first."; exit 1
  fi
done
mvn -DskipTests package
launch() {
  local service="$1" port="$2"
  echo "Starting $service on $port ..."
  nohup java -Xms64m -Xmx384m -jar "$ROOT/$service/target/$service-1.0.0.jar" > ".run/$service.log" 2>&1 &
  local pid=$!
  echo "$pid" > ".run/$service.pid"
  for ((i=0; i<90; i++)); do
    if ! kill -0 "$pid" 2>/dev/null; then
      echo "$service exited. Inspect .run/$service.log"; tail -n 15 ".run/$service.log"; exit 1
    fi
    if curl -fsS "http://localhost:$port/actuator/health" >/dev/null 2>&1; then
      echo "$service healthy."; return
    fi
    sleep 1
  done
  echo "$service did not become healthy. Inspect .run/$service.log"; exit 1
}
launch discovery-server 8761
launch product-service 8081
launch user-service 8082
launch order-service 8083
launch payment-service 8084
launch api-gateway 8080
for ((i=0; i<60; i++)); do
  if curl -fsS http://localhost:8080/api/products >/dev/null 2>&1; then
    echo "All services started and Product Service is reachable through the gateway."
    break
  fi
  sleep 1
done
if ! curl -fsS http://localhost:8080/api/products >/dev/null 2>&1; then
  echo "Services started, but gateway route has not become ready. Inspect .run/api-gateway.log and Eureka."
  exit 1
fi
echo "Eureka: http://localhost:8761  Gateway: http://localhost:8080"
echo "Logs: .run/   Stop: bash scripts/stop-all.sh"
