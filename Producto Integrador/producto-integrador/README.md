# PackOptima — Producto Integrador de Análisis de Algoritmos (Mochila 0/1 · Opción B)

Sistema comparativo de algoritmos para la **asignación de recursos limitados (Problema de la Mochila 0/1)** desarrollado en **Java 21** (núcleo algorítmico, instrumentación y agente basado en reglas) y **Python 3** (gráficas de escalabilidad, proxy teórico y medición de emisiones con CodeCarbon).

> **Acceso rápido a la documentación y evidencias**
> - **[docs/REPORTE.md](docs/REPORTE.md)** — Reporte académico completo (las 10 secciones del mockup: modelado, pseudocódigos, complejidad, optimización, agente basado en reglas, resultados, sostenibilidad *Green Algorithms*, ética y referencias). *(La copia final en PDF también se aloja en `docs/` según la indicación de entrega.)*
> - **[docs/MODELADO.md](docs/MODELADO.md)** — Ficha técnica resumida del modelado matemático y tabla de complejidades.
> - **[resultados/agente_escenarios.txt](resultados/agente_escenarios.txt)** — Salida verificada de los 8 escenarios del Agente Basado en Reglas.
> - **[resultados/](resultados/)** y **[graficas/](graficas/)** — Tablas CSV experimentales, mediciones de CodeCarbon y gráficas PNG.

---

## 1. Requisitos previos

| Herramienta | Versión mínima | Uso | Cómo verificar |
|---|---|---|---|
| **Java JDK** | 19+ *(probado con OpenJDK 21 LTS)* | Compilar y ejecutar algoritmos, pruebas y agente | `java -version` y `javac -version` |
| **Python** | 3.10+ *(probado con Python 3.13)* | Gráficas, proxy teórico y CodeCarbon | `python --version` |

---

## 2. Instalación paso a paso

Abre una terminal dentro de la carpeta `producto-integrador/` y sigue los pasos según tu sistema operativo.

### Opción A — Windows (PowerShell)

```powershell
# 1. (Opcional pero recomendado) Crear y activar un entorno virtual de Python
python -m venv .venv
.\.venv\Scripts\Activate.ps1

# 2. Instalar librerías de Python (matplotlib, pandas, codecarbon)
python -m pip install -r requirements.txt

# 3. Compilar el proyecto Java
New-Item -ItemType Directory -Force out, resultados, graficas | Out-Null
javac -encoding UTF-8 -d out src\*.java

# 4. Verificar que todas las pruebas unitarias pasan (37 verificaciones)
java "-Dstdout.encoding=UTF-8" -cp out Tests
```

> **Nota para PowerShell:** envuelve siempre `"-Dstdout.encoding=UTF-8"` entre comillas dobles para que PowerShell no divida el argumento en el punto.

### Opción B — Linux / macOS / Git Bash

```bash
# 1. (Opcional pero recomendado) Crear y activar un entorno virtual de Python
python3 -m venv .venv
source .venv/bin/activate

# 2. Instalar librerías de Python
python -m pip install -r requirements.txt

# 3. Compilar y correr las pruebas unitarias
bash run_tests.sh
```

---

## 3. Cómo ejecutar cada módulo

### Reproducción completa (todo en un comando — Git Bash / Linux / macOS)

```bash
bash run_all.sh
```

### Ejecución paso a paso (Windows PowerShell o Bash)

> En Bash elimina las comillas alrededor de `-Dstdout.encoding=UTF-8`.

| Qué ejecuta | Comando | Archivo generado |
|---|---|---|
| **Pruebas unitarias** (37 casos: oráculo, contraejemplo voraz, agente) | `java "-Dstdout.encoding=UTF-8" -cp out Tests` | Consola |
| **Demo rápida** (`n=15`, las 4 estrategias) | `java "-Dstdout.encoding=UTF-8" -cp out Main demo` | Consola |
| **Experimento principal** (6 tamaños aleatorios: `10` a `1000`) | `java "-Dstdout.encoding=UTF-8" -cp out Main experimento` | `resultados/experimento.csv` |
| **Caso correlacionado** (caso difícil para la poda: `10` a `50`) | `java "-Dstdout.encoding=UTF-8" -cp out Main correlacionado` | `resultados/correlacionado.csv` |
| **Optimización antes/después** (sin poda vs. con poda) | `java "-Dstdout.encoding=UTF-8" -cp out Main optimizacion` | `resultados/optimizacion.csv` |
| **Agente basado en reglas** (8 escenarios: normal, R4, límite, R5, inválidos) | `java "-Dstdout.encoding=UTF-8" -cp out Main agente` | `resultados/agente_escenarios.txt` |
| **Medición individual CSV** (`fb`, `bt`, `pd` o `voraz`) | `java -cp out Main single bt 500` | Consola (CSV) |
| **Lote continuo** (para medición estable de energía) | `java -cp out Main batch pd 100 1000` | Consola (CSV) |
| **Sostenibilidad (CodeCarbon offline, México)** | `python scripts/codecarbon_runner.py` | `resultados/codecarbon_por_estrategia.csv` |
| **Proxy teórico de operaciones** (independiente de hardware) | `python scripts/proxy_teorico.py` | `resultados/proxy_teorico.csv` |
| **Gráficas PNG** (tiempo, memoria, optimización y emisiones) | `python scripts/graficas.py` | `graficas/*.png` |

---

## 4. Estructura del repositorio

```text
producto-integrador/
├── README.md                     # Esta guía de instalación y uso
├── .gitignore                    # Ignora binarios Java (out/, *.class) y caché Python
├── docs/
│   ├── MODELADO.md               # Ficha resumida del modelado formal y complejidad
│   ├── REPORTE.md                # Reporte académico integral (10 secciones)
│   └── REPORTE.pdf               # Copia final en PDF del reporte (entrega duplicada en GitHub)
├── src/
│   ├── Instancia.java            # Modelo, validaciones y generadores (semilla fija 42)
│   ├── Resultado.java            # Contenedor de solución y métricas medidas
│   ├── Estrategia.java           # Interfaz común de estrategias
│   ├── FuerzaBruta.java          # Algoritmo base — O(n * 2^n)
│   ├── BacktrackingSimple.java   # v1.0 sin poda (línea base de optimización)
│   ├── BacktrackingPoda.java     # Estrategia Unidad 2 + optimización v2.0 (cota fraccionaria)
│   ├── ProgramacionDinamica.java # Estrategia Unidad 3 — O(n * W)
│   ├── Voraz.java                # Estrategia extra opcional (heurística v/w) — O(n log n)
│   ├── Medidor.java              # Tiempo (nanoTime), memoria (ThreadMXBean) y calidad
│   ├── AgenteReglas.java         # Módulo obligatorio de agente determinista (reglas R0–R5)
│   ├── Experimento.java          # Protocolo experimental, calentamiento JIT y CSV
│   ├── Main.java                 # Punto de entrada CLI
│   └── Tests.java                # Suite de 37 pruebas unitarias
├── scripts/
│   ├── codecarbon_runner.py      # Medición empírica de energía/CO2e por lotes continuos
│   ├── proxy_teorico.py          # Estimación teórica de operaciones elementales
│   └── graficas.py               # Generación de las 7 gráficas en escala logarítmica
├── resultados/                   # CSVs experimentales, CodeCarbon y escenarios del agente
├── graficas/                     # Figuras PNG incrustadas en docs/REPORTE.md
├── capturas/                     # Capturas PNG de ejecución en consola (Anexo C)
├── requirements.txt              # Dependencias Python: matplotlib, pandas, codecarbon
├── run_all.sh                    # Flujo completo automatizado (Bash)
└── run_tests.sh                  # Compilación y pruebas unitarias (Bash)
```

---

## 5. Reproducibilidad y hardware de referencia

- **Semilla fija (`42`):** todas las instancias aleatorias y correlacionadas generan exactamente los mismos datos y valores óptimos en cualquier equipo.
- **Hardware usado para los resultados incluidos:** `Intel Core i5-11320H @ 3.20GHz` (4 núcleos / 8 hilos), `31.74 GB` RAM usable, Windows 11 Pro, OpenJDK 21 y CodeCarbon `3.3.3` (registrado automáticamente en `resultados/codecarbon_por_estrategia.csv`).
- Si ejecutas el proyecto en otro equipo, los tiempos y las emisiones variarán según tu procesador, pero el valor óptimo, la calidad y el número de operaciones se mantendrán idénticos.
