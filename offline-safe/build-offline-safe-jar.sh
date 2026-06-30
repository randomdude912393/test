#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
DEPS="$ROOT/.deps"
CLASSES="$ROOT/build/classes"
JAR_OUT="$ROOT/build/libs/waterclient-v3-offline-safe.jar"
LOADER_JAR="$DEPS/fabric-loader-0.18.4.jar"
mkdir -p "$DEPS" "$CLASSES" "$(dirname "$JAR_OUT")"
if [[ ! -f "$LOADER_JAR" ]]; then
  curl -fsSL -o "$LOADER_JAR" "https://maven.fabricmc.net/net/fabricmc/fabric-loader/0.18.4/fabric-loader-0.18.4.jar"
fi
rm -rf "$CLASSES"
mkdir -p "$CLASSES"
javac --release 21 -cp "$LOADER_JAR" -d "$CLASSES" "$ROOT/src/main/java/com/water/WaterClient.java"
jar --create --file "$JAR_OUT" -C "$CLASSES" . -C "$ROOT/src/main/resources" .
echo "$JAR_OUT"
