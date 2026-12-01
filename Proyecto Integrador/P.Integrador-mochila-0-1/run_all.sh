#!/usr/bin/env bash
set -euo pipefail

mkdir -p out resultados graficas
javac -d out src/*.java
java -cp out Tests
java -cp out Main experimento
java -cp out Main correlacionado
java -cp out Main optimizacion
java -cp out Main agente

for n in 10 20; do
    java -cp out Main single fb "$n"
done
for estrategia in bt pd; do
    for n in 10 20 50 100 500 1000; do
        java -cp out Main single "$estrategia" "$n"
    done
done

python scripts/codecarbon_runner.py
python scripts/graficas.py
python scripts/proxy_teorico.py
