#!/usr/bin/env bash
set -euo pipefail
JDK=/tmp/absentmotion-jdk
mkdir -p "$JDK"
curl -fsSL 'https://api.adoptium.net/v3/binary/latest/21/ga/linux/x64/jdk/hotspot/normal/eclipse' | tar -xz --strip-components=1 -C "$JDK"
export JAVA_HOME="$JDK"
export PATH="$JAVA_HOME/bin:$PATH"
java -version
./gradlew -p web wasmJsBrowserDistribution --no-daemon
cp web/public/index.html web/build/dist/wasmJs/productionExecutable/index.html
