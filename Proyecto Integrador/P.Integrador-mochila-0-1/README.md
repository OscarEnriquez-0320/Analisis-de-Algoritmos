# Producto Integrador — Análisis de Algoritmos (Mochila 0/1, Java)

## Requisitos
- JDK 19+ (probado con 21). Para gráficas y CodeCarbon (siguiente fase): Python 3 con `matplotlib`, `pandas`, `codecarbon`.

## Compilar
    mkdir -p out && javac -d out src/*.java

## Ejecutar
    java -Dstdout.encoding=UTF-8 -cp out Main demo          # una instancia pequeña, 3 estrategias
    java -Dstdout.encoding=UTF-8 -cp out Main experimento   # 6 tamaños -> resultados/experimento.csv
    java -Dstdout.encoding=UTF-8 -cp out Main optimizacion  # antes/después -> resultados/optimizacion.csv
    java -Dstdout.encoding=UTF-8 -cp out Main agente        # 3 escenarios del agente de reglas
    java -cp out Main single bt 500                        # una medición CSV: estrategia, n, tiempo, memoria, operaciones
    java -cp out Tests                                      # casos de prueba de resultado conocido

Semilla fija (42): los resultados son reproducibles en datos; los tiempos varían según el hardware.

## Estructura
    src/Instancia, Resultado, Estrategia   modelo
    src/FuerzaBruta                        algoritmo base
    src/BacktrackingSimple / Poda          estrategia 1 (antes / después de optimizar)
    src/ProgramacionDinamica               estrategia 2
    src/Medidor                            tiempo, memoria, validación, calidad
    src/AgenteReglas                       agente basado en reglas
    src/Experimento, Main                  pruebas y punto de entrada
    docs/MODELADO.md                       modelado formal y complejidad

## Fase 2: datos correlacionados, gráficas y sostenibilidad
    java -Dstdout.encoding=UTF-8 -cp out Main correlacionado   # caso difícil para la poda
    pip install matplotlib pandas codecarbon
    python scripts/graficas.py          # PNG en graficas/
    python scripts/proxy_teorico.py     # estimación teórica por orden de complejidad
    python scripts/codecarbon_runner.py # CodeCarbon por estrategia y tamaño -> resultados/codecarbon_por_estrategia.csv

    Para repetir el flujo completo se puede ejecutar `bash run_all.sh`; para compilar y correr solo las pruebas, `bash run_tests.sh`.
    Las dependencias Python se instalan con `python -m pip install -r requirements.txt`.
Los resultados incluidos en resultados/ se generaron en un entorno de prueba: **vuelve a correr todo en la computadora del equipo**
y reporta ese hardware (CodeCarbon guarda CPU y RAM en resultados/sostenibilidad.csv).
