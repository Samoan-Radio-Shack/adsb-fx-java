#!/usr/bin/env bash
#
# Start adsb-fx (Java).
#   ./run.sh              build (if needed) and run
#   ./run.sh --rebuild    force a clean rebuild first
#
# Maven's javafx plugin puts JavaFX on the module path, so nothing else needs
# installing beyond a JDK 21 and Maven.
#
set -euo pipefail

# Work from this script's directory so pom.xml resolves when double-clicked.
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  :
elif ! command -v java >/dev/null 2>&1; then
  echo "Error: Java not found. Install a JDK 21+ (https://adoptium.net) and try again." >&2
  exit 1
fi

if [[ -x "./mvnw" ]]; then
  MVN="./mvnw"
elif command -v mvn >/dev/null 2>&1; then
  MVN="mvn"
else
  echo "Error: Maven not found. Install Maven (https://maven.apache.org) and try again." >&2
  exit 1
fi

GOALS=(javafx:run)
if [[ "${1:-}" == "--rebuild" ]]; then
  GOALS=(clean javafx:run)
  shift
fi

echo "Starting adsb-fx… (the very first run downloads dependencies and can take a minute)"
exec "$MVN" --quiet "${GOALS[@]}"
