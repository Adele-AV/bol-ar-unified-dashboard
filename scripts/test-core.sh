#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
out=$(mktemp -d); trap 'rm -rf "$out"' EXIT
javac -d "$out" $(find backend/src/main/java/com/example/banking/model backend/src/main/java/com/example/banking/service -name '*.java') backend/src/test/java/com/example/banking/service/CoreChecks.java
java -cp "$out" com.example.banking.service.CoreChecks
