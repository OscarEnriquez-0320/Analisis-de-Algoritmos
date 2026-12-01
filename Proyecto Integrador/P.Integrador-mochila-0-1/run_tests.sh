#!/usr/bin/env bash
set -euo pipefail

mkdir -p out
javac -d out src/*.java
java -cp out Tests
