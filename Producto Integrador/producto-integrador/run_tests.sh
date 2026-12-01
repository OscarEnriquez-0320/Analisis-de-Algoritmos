#!/usr/bin/env bash
set -euo pipefail

mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -Dstdout.encoding=UTF-8 -cp out Tests
