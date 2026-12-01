#!/usr/bin/env bash
set -euo pipefail

mkdir -p out resultados graficas
javac -encoding UTF-8 -d out src/*.java
java -Dstdout.encoding=UTF-8 -cp out Tests
java -Dstdout.encoding=UTF-8 -cp out Main demo
java -Dstdout.encoding=UTF-8 -cp out Main experimento
java -Dstdout.encoding=UTF-8 -cp out Main correlacionado
java -Dstdout.encoding=UTF-8 -cp out Main optimizacion
java -Dstdout.encoding=UTF-8 -cp out Main agente

python scripts/codecarbon_runner.py
python scripts/proxy_teorico.py
python scripts/graficas.py
