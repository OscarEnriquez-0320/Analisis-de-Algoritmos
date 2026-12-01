# PackOptima — Sistema Comparativo de Asignación de Recursos (Mochila 0/1)

## Producto Integrador Semestral · Análisis de Algoritmos · Semestre 2026-2

| Campo | Valor |
|---|---|
| **Materia** | Análisis de Algoritmos (Ingeniería en Sistemas Computacionales) |
| **Institución** | Universidad Autónoma de Tamaulipas |
| **Semestre** | Segundo semestre 2026 |
| **Profesor(es)** | Muñoz Quintero Dante Adolfo |
| **Integrantes** | Montoya Luna Victor Jonathan (Líder Modelado y Análisis) · De la Vega Francisco Alejandro (Implementación) · Del Ángel Enríquez Oscar (Optimización y Agente) · Rodriguez Monroy Julio Armando (Experimentación y Sostenibilidad) |
| **Problemática Elegida** | Opción B — Asignación de recursos limitados a un conjunto de tareas o paquetes (Mochila 0/1) |
| **Repositorio** | [https://github.com/OscarEnriquez-0320/Analisis-de-Algoritmos/tree/main/Producto%20Integrador] |
| **Fecha** | Noviembre 2026 |

---

## Tabla de Contenidos

1. [Introducción y Contexto del Problema](#sección-1--introducción-y-contexto-del-problema)
2. [Modelado Formal de la Problemática (Opción B)](#sección-2--modelado-formal-de-la-problemática-opción-b)
   - 2.1 Definición de entradas, salidas y restricciones
   - 2.2 Función objetivo
   - 2.3 Estructuras de datos seleccionadas
3. [Estrategias Algorítmicas y Análisis Teórico](#sección-3--estrategias-algorítmicas-y-análisis-teórico)
   - 3.1 Estrategia Base: Fuerza Bruta (Generación Exhaustiva por Máscara de Bits)
   - 3.2 Estrategia Unidad 2: Backtracking con Poda por Cota Superior (*Branch & Bound*)
   - 3.3 Estrategia Unidad 3: Programación Dinámica (Mochila 0/1) y Estrategia Extra Opcional: Voraz
   - 3.4 Tabla comparativa de complejidad teórica
4. [Implementación y Optimización](#sección-4--implementación-y-optimización)
   - 4.1 Estructura del proyecto y reproducibilidad
   - 4.2 Código fuente de las estrategias principales
   - 4.3 Optimización aplicada (Comparativa Antes vs. Después)
5. [Módulo de Agente Basado en Reglas (Obligatorio)](#sección-5--módulo-de-agente-basado-en-reglas-obligatorio)
   - 5.1 Arquitectura y base de reglas explícitas
   - 5.2 Pruebas de validación (Normal, Velocidad, Límite, Sin Candidatas e Inválidas)
6. [Evaluación Experimental y Escalabilidad](#sección-6--evaluación-experimental-y-escalabilidad)
   - 6.1 Diseño del experimento y entorno de pruebas
   - 6.2 Resultados de tiempo de ejecución, memoria y calidad de solución
   - 6.3 Gráficas de escalabilidad
7. [Sostenibilidad Computacional (Green Algorithms)](#sección-7--sostenibilidad-computacional-green-algorithms)
   - 7.1 Medición real de emisiones con CodeCarbon
   - 7.2 Estimación teórica simplificada (Proxy de operaciones)
   - 7.3 Reflexión crítica sobre eficiencia energética
8. [Módulo de IA Generativa (Opcional / Crédito Extra)](#sección-8--módulo-de-ia-generativa-opcional--crédito-extra)
9. [Limitaciones, Ética Algorítmica y Conclusiones](#sección-9--limitaciones-ética-algorítmica-y-conclusiones)
   - 9.1 Limitaciones encontradas y ética algorítmica
   - 9.2 Conclusiones individuales
10. [Referencias](#sección-10--referencias)
11. [Anexo A — Orden de Exposición Oral](#anexo-a--guía-de-orden-para-la-exposición-oral-15-min)
12. [Anexo B — Código Fuente Completo del Proyecto](#anexo-b--código-fuente-completo-del-proyecto)
13. [Anexo C — Capturas de Pantalla de Ejecución](#anexo-c--capturas-de-pantalla-de-ejecución)

---

## Sección 1 — Introducción y Contexto del Problema

La asignación óptima de recursos limitados es un problema clásico y ubicuo en ingeniería, logística y cómputo en la nube: desde decidir qué paquetes cargar en un vehículo con límite de peso, hasta seleccionar qué tareas o proyectos ejecutar bajo un presupuesto fijo. En su formulación discreta conocida como **problema de la mochila 0/1** (*0/1 Knapsack Problem*), cada elemento debe tomarse completo o descartarse. Dado que el espacio de combinaciones posibles crece exponencialmente como $2^n$, las soluciones ingenuas se vuelven computacionalmente intratables a partir de pocas decenas de elementos.

El presente proyecto implementa un sistema comparativo desarrollado en **Java 21** (núcleo algorítmico, instrumentación de tiempo/memoria y agente basado en reglas) complementado con **Python 3.13** (`matplotlib`, `pandas` y `codecarbon`) para el análisis de escalabilidad, estimación teórica de trabajo y evaluación de sostenibilidad computacional. El sistema permite medir y contrastar en condiciones reproducibles (semilla aleatoria fija `42`) el compromiso (*trade-off*) entre **tiempo de ejecución**, **consumo de memoria**, **calidad de solución** y **huella energética/emisiones de $\text{CO}_2\text{e}$**.

Para cubrir íntegramente las Unidades 2, 3 y 4 del curso, se implementan cuatro estrategias: un algoritmo base de **Fuerza Bruta**, **Backtracking con poda por cota superior** (junto con su versión inicial sin poda para documentar la optimización antes/después), **Programación Dinámica** (mochila 0/1 exacta con reconstrucción de solución) y, como mérito adicional opcional, una **Heurística Voraz por razón valor/peso** para contrastar velocidad contra pérdida de optimalidad. Sobre las métricas reales producidas por estas estrategias opera un **Agente Basado en Reglas** completamente determinista y sin dependencia de servicios externos.

El resto de este documento se organiza siguiendo el rigor metodológico de la asignatura: la Sección 2 formaliza matemáticamente el problema y justifica sus estructuras de datos; la Sección 3 presenta los pseudocódigos y demostraciones de complejidad; la Sección 4 detalla la arquitectura reproducible y la optimización aplicada; la Sección 5 documenta el agente basado en reglas y sus pruebas; las Secciones 6 y 7 analizan la escalabilidad experimental y la sostenibilidad bajo los principios de *Green Algorithms*; finalmente, las Secciones 8 a 10 cubren el módulo opcional de IA, limitaciones, ética algorítmica, conclusiones del equipo y referencias.

---

## Sección 2 — Modelado Formal de la Problemática [Opción B]

### 2.1 Definición de entradas, salidas y restricciones

El problema de asignación de recursos limitados (Mochila 0/1) se modela formalmente mediante una instancia $I = (n, w, v, W)$, donde:

- **Entradas:**
  - $n \in \mathbb{Z}^+$ ($n \ge 1$): número de paquetes o tareas candidatas, indexadas en $\{0, 1, \dots, n-1\}$.
  - $w = (w_0, w_1, \dots, w_{n-1}) \in (\mathbb{Z}^+)^n$: vector de pesos o consumos de recurso, con $w_i > 0$ para todo $i \in \{0, \dots, n-1\}$.
  - $v = (v_0, v_1, \dots, v_{n-1}) \in \mathbb{Z}_{\ge 0}^n$: vector de valores o utilidades asociadas a cada elemento, con $v_i \ge 0$.
  - $W \in \mathbb{Z}_{\ge 0}$: capacidad máxima disponible del recurso (vehículo o mochila).

- **Salidas:**
  - Un vector de decisión binario $x = (x_0, x_1, \dots, x_{n-1}) \in \{0, 1\}^n$ (representado como `boolean[] seleccion`), donde $x_i = 1$ indica que el paquete $i$ es seleccionado y $x_i = 0$ que es descartado.
  - El valor total acumulado $V(x) = \sum_{i=0}^{n-1} v_i x_i$ y el peso total consumido $P(x) = \sum_{i=0}^{n-1} w_i x_i$.

- **Restricciones:**
  1. **Restricción de capacidad:** $\sum_{i=0}^{n-1} w_i x_i \le W$.
  2. **Restricción de binariedad (0/1):** $x_i \in \{0, 1\}\;\forall i \in \{0, \dots, n-1\}$ (no se permite fraccionar paquetes ni seleccionar el mismo paquete más de una vez).
  3. **Integridad de entrada (validada en `Instancia`):** $w \neq \text{null}$, $v \neq \text{null}$, $|w| = |v| = n \ge 1$, $W \ge 0$, $w_i > 0$ y $v_i \ge 0$. Cualquier violación se rechaza con `IllegalArgumentException`.

### 2.2 Función objetivo

El objetivo del sistema es encontrar un vector factible $x^* \in \mathcal{F}$ que maximice el valor total asignado:

$$\max_{x \in \{0,1\}^n} V(x) = \sum_{i=0}^{n-1} v_i x_i \qquad \text{sujeto a} \qquad \sum_{i=0}^{n-1} w_i x_i \le W$$

donde $\mathcal{F} = \left\{ x \in \{0,1\}^n \;\middle|\; \sum_{i=0}^{n-1} w_i x_i \le W \right\}$ denota el conjunto de todas las asignaciones factibles.

### 2.3 Estructuras de datos seleccionadas

| Componente | Estructura Elegida | Justificación Técnica y Complejidad de Acceso |
|---|---|---|
| **Representación de la instancia** | Arreglos primitivos `int[] pesos`, `int[] valores` | Almacenamiento contiguo en memoria sin sobrecarga de *boxing* de objetos (`Integer`). Permite acceso indexado en $O(1)$ y aprovecha la localidad espacial de caché. |
| **Generación de subconjuntos (Fuerza Bruta)** | Entero de 64 bits `long mask` como máscara de bits | Representa cada uno de los $2^n$ subconjuntos en 8 bytes fijos ($O(1)$ espacio auxiliar), evitando crear $2^n$ arreglos o colecciones en el *heap* de la JVM. |
| **Estado de exploración (Backtracking)** | Arreglos `boolean[] actual` y `boolean[] mejorSel` | Permite marcar y desmarcar decisiones en el árbol recursivo en tiempo $O(1)$ (*in-place*) y copiar únicamente cuando se mejora el óptimo actual en $O(n)$. |
| **Ordenamiento por densidad (Backtracking con poda y Voraz)** | Arreglo de índices `Integer[] orden` + arreglos reordenados `int[] w, v, idx` | Ordena por razón $v_i / w_i$ descendente usando multiplicación cruzada entera `Long.compare((long) v[b]*w[a], (long) v[a]*w[b])` en $O(n \log n)$, eliminando errores de punto flotante. |
| **Tabla de subproblemas (Programación Dinámica)** | Matriz bidimensional `int[][] dp` de $(n+1) \times (W+1)$ | Almacena la solución óptima de cada subproblema `(i, c)` con lectura/escritura en $O(1)$ y permite reconstruir el vector binario exacto $x^*$ hacia atrás en $O(n)$. |

---

## Sección 3 — Estrategias Algorítmicas y Análisis Teórico

### 3.1 Estrategia Base: Fuerza Bruta (Generación Exhaustiva por Máscara de Bits)

Evalúa de manera exhaustiva todos los $2^n$ subconjuntos posibles mediante un contador binario `mask` desde $0$ hasta $2^n - 1$. Por cada máscara suma los pesos y valores de los bits encendidos; si el peso acumulado no excede $W$ y el valor supera el mejor conocido, actualiza la mejor máscara. Por seguridad computacional, se establece una cota operativa `LIMITE_N = 25` ($2^{25} = 33{,}554{,}432$ subconjuntos).

**Pseudocódigo — Fuerza Bruta:**

```text
ALGORITMO MochilaFuerzaBruta(pesos, valores, n, W)
ENTRADA: arreglos pesos[0..n-1], valores[0..n-1], entero n, capacidad W
SALIDA:  vector binario seleccion[0..n-1], mejorValor, pesoTotal

1.  mejorValor <- 0
2.  mejorMask  <- 0
3.  PARA mask <- 0 HASTA (2^n - 1) HACER
4.      pesoActual  <- 0
5.      valorActual <- 0
6.      PARA i <- 0 HASTA n - 1 HACER
7.          SI el bit i de mask es 1 ENTONCES
8.              pesoActual  <- pesoActual + pesos[i]
9.              valorActual <- valorActual + valores[i]
10.         FIN SI
11.     FIN PARA
12.     SI pesoActual <= W Y valorActual > mejorValor ENTONCES
13.         mejorValor <- valorActual
14.         mejorMask  <- mask
15.     FIN SI
16. FIN PARA
17. Reconstruir seleccion[0..n-1] a partir de los bits de mejorMask
18. RETORNAR (seleccion, mejorValor, pesoTotal)
```

- **Análisis Temporal:** El ciclo externo ejecuta exactamente $2^n$ iteraciones (línea 3). En cada iteración, el ciclo interno recorre los $n$ elementos (línea 6) realizando trabajo constante $O(1)$ por bit. La reconstrucción final toma $O(n)$. Por lo tanto, en mejor caso, caso promedio y peor caso:
  $$T(n) = \sum_{mask=0}^{2^n - 1} c \cdot n + O(n) = \Theta(n \cdot 2^n)$$
- **Análisis Espacial:** El ciclo principal solo mantiene variables escalares (`mask`, `mejorMask`, `pesoActual`, `valorActual`) en espacio auxiliar $O(1)$, más el vector de salida `seleccion` de tamaño $n$, dando espacio total $S(n) = O(n)$.

---

### 3.2 Estrategia Unidad 2: Backtracking con Poda por Cota Superior (*Branch & Bound*)

Explora el árbol binario de decisiones (tomar o no tomar cada objeto) aplicando dos mejoras decisivas respecto al backtracking ingenuo (`BacktrackingSimple`, que únicamente verifica factibilidad de peso):

1. **Ordenamiento previo por razón $v_i / w_i$ descendente:** garantiza que la primera rama completamente explorada (tomar primero los objetos más densos) produzca de inmediato una cota inferior de alta calidad (equivalente a la solución voraz).
2. **Poda por cota superior fraccionaria:** en cada nodo $(k, \text{peso}, \text{valor})$, se calcula cuánto valor máximo adicional podría obtenerse llenando la capacidad restante $W - \text{peso}$ con los objetos $k \dots n-1$ permitiendo fraccionar el último objeto (relajación lineal de la mochila). Como todos los valores son enteros, el óptimo entero alcanzable en ese subárbol no puede superar $\lfloor \text{valor} + \text{cota}(k, W - \text{peso}) \rfloor$. Si dicha cota es $\le \text{mejor}$, toda la rama se descarta de inmediato sin perder optimalidad.

**Pseudocódigo — Backtracking con Poda:**

```text
FUNCION CotaFraccionaria(k, restante, w, v, n)
1.  suma <- 0.0
2.  PARA j <- k HASTA n - 1 HACER
3.      SI w[j] <= restante ENTONCES
4.          restante <- restante - w[j]
5.          suma <- suma + v[j]
6.      SINO
7.          suma <- suma + (v[j] * restante) / w[j]
8.          ROMPER
9.      FIN SI
10. FIN PARA
11. RETORNAR PISO(suma)

ALGORITMO MochilaBacktrackingPoda(pesos, valores, n, W)
ENTRADA: arreglos pesos, valores, n, capacidad W
SALIDA:  vector binario seleccion, mejorValor

1.  Ordenar índices idx[0..n-1] por valores[i]/pesos[i] descendente
2.  Construir w[k] <- pesos[idx[k]], v[k] <- valores[idx[k]]
3.  mejor <- 0; actual[0..n-1] <- falso; mejorSel[0..n-1] <- falso
4.  LLAMAR BT(0, 0, 0)
5.  Mapear mejorSel a índices originales usando idx
6.  RETORNAR (seleccion, mejor)

PROCEDIMIENTO BT(k, peso, valor)
1.  SI tiempoExcedido ENTONCES RETORNAR
2.  SI valor > mejor ENTONCES
3.      mejor <- valor
4.      mejorSel <- copiar(actual)
5.  FIN SI
6.  SI k == n ENTONCES RETORNAR
7.  SI valor + CotaFraccionaria(k, W - peso, w, v, n) <= mejor ENTONCES
8.      RETORNAR                                     // PODA DE SUBÁRBOL
9.  FIN SI
10. SI peso + w[k] <= W ENTONCES                   // rama "tomar"
11.     actual[k] <- verdadero
12.     BT(k + 1, peso + w[k], valor + v[k])
13.     actual[k] <- falso
14. FIN SI
15. BT(k + 1, peso, valor)                         // rama "no tomar"
```

- **Análisis Temporal:**
  - *Preprocesamiento:* el ordenamiento toma $O(n \log n)$.
  - *Peor caso:* cuando la cota fraccionaria es muy holgada y no logra podar (como en instancias fuertemente correlacionadas), el árbol binario puede visitar hasta $O(2^n)$ nodos. Dado que `CotaFraccionaria` recorre hasta $O(n)$ objetos restantes por nodo, la cota estricta de la implementación es $O(n \cdot 2^n)$ (en la literatura de *Branch & Bound* se cita $O(2^n)$ en términos de nodos visitados).
  - *Mejor caso y comportamiento práctico:* si la primera rama ya alcanza el óptimo y todas las ramas alternativas se podan inmediatamente, se visitan $O(n)$ nodos; como `CotaFraccionaria` cuesta hasta $O(n)$ por nodo en esta implementación, el mejor caso real es $O(n^2)$ (en lugar de $O(n \log n)$ si se usaran sumas prefijas con búsqueda binaria). En instancias aleatorias el número de nodos visitados crece casi linealmente en la práctica (ver Sección 6).
- **Análisis Espacial:** La profundidad máxima de la pila de recursión es $n$, y los arreglos `orden`, `idx`, `w`, `v`, `actual` y `mejorSel` ocupan cada uno $O(n)$. Por tanto, $S(n) = O(n)$.

---

### 3.3 Estrategia Unidad 3: Programación Dinámica (Mochila 0/1) y Estrategia Extra Opcional: Voraz

#### A) Programación Dinámica (Estrategia Obligatoria Unidad 3)

Aprovecha la **subestructura óptima** y los **subproblemas superpuestos** de la mochila 0/1. Sea $dp[i][c]$ el máximo valor alcanzable considerando los primeros $i$ objetos con capacidad $c \in \{0, \dots, W\}$. La relación de recurrencia es:

$$dp[i][c] = \begin{cases} 0 & \text{si } i = 0 \text{ o } c = 0 \\ dp[i-1][c] & \text{si } w_{i-1} > c \\ \max\big(dp[i-1][c],\; dp[i-1][c - w_{i-1}] + v_{i-1}\big) & \text{si } w_{i-1} \le c \end{cases}$$

**Pseudocódigo — Programación Dinámica:**

```text
ALGORITMO MochilaProgramacionDinamica(pesos, valores, n, W)
ENTRADA: arreglos pesos[0..n-1], valores[0..n-1], n, capacidad W
SALIDA:  vector binario seleccion[0..n-1], valorOptimo

1.  Crear matriz dp[0..n][0..W] inicializada en 0
2.  PARA i <- 1 HASTA n HACER
3.      wi <- pesos[i - 1]
4.      vi <- valores[i - 1]
5.      PARA c <- 0 HASTA W HACER
6.          dp[i][c] <- dp[i - 1][c]
7.          SI c >= wi Y dp[i - 1][c - wi] + vi > dp[i][c] ENTONCES
8.              dp[i][c] <- dp[i - 1][c - wi] + vi
9.          FIN SI
10.     FIN PARA
11. FIN PARA
12. // Reconstrucción hacia atrás del vector binario óptimo
13. c <- W; seleccion[0..n-1] <- falso
14. PARA i <- n HASTA 1 PASO -1 HACER
15.     SI dp[i][c] != dp[i - 1][c] ENTONCES
16.         seleccion[i - 1] <- verdadero
17.         c <- c - pesos[i - 1]
18.     FIN SI
19. FIN PARA
20. RETORNAR (seleccion, dp[n][W])
```

- **Análisis Temporal:** Los dos ciclos anidados (líneas 2 y 5) evalúan exactamente $n \cdot (W + 1)$ celdas con costo $O(1)$ por celda, y la reconstrucción (línea 14) toma $\Theta(n)$. Por tanto, en todos los casos:
  $$T(n, W) = \Theta(n \cdot W)$$
  Esta complejidad es **pseudo-polinomial**, ya que es polinomial en el *valor numérico* de $W$, pero exponencial respecto al número de bits $\log_2 W$ necesarios para representar $W$.
- **Análisis Espacial:** La tabla completa `dp` requiere $(n+1)(W+1)$ enteros de 4 bytes, es decir, $S(n, W) = \Theta(n \cdot W)$ (más $O(n)$ para `seleccion`). Si solo se requiriera el valor escalar sin reconstruir los objetos elegidos, podría reducirse a $O(W)$ usando un arreglo unidimensional.

#### B) Heurística Voraz por Valor/Peso (Estrategia Extra Opcional)

Ordena los objetos de mayor a menor densidad $v_i / w_i$ y agrega cada objeto que quepa en la capacidad restante en una sola pasada.

**Pseudocódigo — Heurística Voraz:**

```text
ALGORITMO MochilaVoraz(pesos, valores, n, W)
ENTRADA: arreglos pesos[0..n-1], valores[0..n-1], n, capacidad W
SALIDA:  vector binario seleccion[0..n-1], valorTotal

1.  Ordenar índices orden[0..n-1] por valores[i]/pesos[i] descendente
2.  restante <- W; valorTotal <- 0; seleccion[0..n-1] <- falso
3.  PARA CADA i EN orden HACER
4.      SI pesos[i] <= restante ENTONCES
5.          seleccion[i] <- verdadero
6.          restante <- restante - pesos[i]
7.          valorTotal <- valorTotal + valores[i]
8.      FIN SI
9.  FIN PARA
10. RETORNAR (seleccion, valorTotal)
```

- **Análisis Temporal:** El ordenamiento `Arrays.sort` (TimSort) cuesta $O(n \log n)$ y el recorrido lineal cuesta $O(n)$, dando $T(n) = O(n \log n)$.
- **Análisis Espacial:** El arreglo `orden` y el vector `seleccion` ocupan $S(n) = O(n)$.
- **No garantía de óptimo (contraejemplo verificado en `Tests.java`):** con $w = [10, 20, 30]$, $v = [60, 100, 120]$ y $W = 50$, las razones son $[6.0, 5.0, 4.0]$. Voraz selecciona los objetos $0$ y $1$ ($P=30$, $V=160$), mientras que el óptimo global selecciona los objetos $1$ y $2$ ($P=50$, $V=220$, calidad voraz $= 72.7\%$).

---

### 3.4 Tabla comparativa de complejidad teórica

| Estrategia | Paradigma | Mejor caso | Caso promedio | Peor caso | Espacio auxiliar | Espacio total | ¿Garantiza Óptimo Global? |
|---|---|---|---|---|---|---|---|
| **Fuerza Bruta** | Búsqueda exhaustiva (Base) | $\Theta(n \cdot 2^n)$ | $\Theta(n \cdot 2^n)$ | $\Theta(n \cdot 2^n)$ | $O(1)$ | $O(n)$ | Sí *(solo viable para $n \le 25$)* |
| **Backtracking sin poda** | Exploración DFS *(v1.0)* | $O(2^n)$ | $O(2^n)$ | $O(2^n)$ | $O(n)$ | $O(n)$ | Sí *(si no excede timeout)* |
| **Backtracking con poda** | Branch & Bound (Unidad 2) | $O(n^2)$ *(por costo de `cota`)* | Empíricamente subcuadrático en aleatorios | $O(n \cdot 2^n)$ *(nodos: $O(2^n)$)* | $O(n)$ | $O(n)$ | Sí *(si termina completo)* |
| **Programación Dinámica** | Programación Dinámica (Unidad 3) | $\Theta(n \cdot W)$ | $\Theta(n \cdot W)$ | $\Theta(n \cdot W)$ | $\Theta(n \cdot W)$ | $\Theta(n \cdot W) + O(n)$ | Sí *(exacto pseudo-polinomial)* |
| **Voraz (Valor/Peso)** | Heurística Voraz *(Extra opcional)* | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | $O(n)$ | No *(aproximación rápida)* |

> Unidad natural de operación registrada en las mediciones experimentales: subconjuntos evaluados (Fuerza Bruta), nodos visitados (Backtracking), celdas calculadas en `dp` (Programación Dinámica) e ítems evaluados tras el ordenamiento (Voraz).

---

## Sección 4 — Implementación y Optimización

### 4.1 Estructura del proyecto y reproducibilidad

```text
producto-integrador/
├── docs/
│   ├── MODELADO.md               # Modelado formal resumido
│   └── REPORTE.md                # Presente reporte integral
├── src/
│   ├── Instancia.java            # Modelo, validación y generadores (aleatorio / correlacionado)
│   ├── Resultado.java            # Estructura de salida y métricas medidas
│   ├── Estrategia.java           # Contrato común de estrategias
│   ├── FuerzaBruta.java          # Algoritmo base O(n * 2^n)
│   ├── BacktrackingSimple.java   # v1.0 sin poda por cota (línea base de optimización)
│   ├── BacktrackingPoda.java     # v2.0 optimizada con orden v/w y cota fraccionaria
│   ├── ProgramacionDinamica.java # Estrategia Unidad 3 O(n * W)
│   ├── Voraz.java                # Estrategia extra opcional O(n log n)
│   ├── Medidor.java              # Instrumentación (System.nanoTime + ThreadMXBean) y verificación
│   ├── AgenteReglas.java         # Agente determinista basado en reglas (R0-R5)
│   ├── Experimento.java          # Protocolo experimental, calentamiento JIT y CSV
│   ├── Main.java                 # CLI (demo, experimento, correlacionado, optimizacion, agente, single, batch)
│   └── Tests.java                # 37 verificaciones unitarias (casos conocidos, oráculo y agente)
├── scripts/
│   ├── codecarbon_runner.py      # Medición de energía y CO2e por lotes con CodeCarbon
│   ├── proxy_teorico.py          # Cálculo del proxy teórico independiente de hardware
│   └── graficas.py               # Generación de gráficas PNG en escala logarítmica
├── resultados/                   # CSVs experimentales, CodeCarbon y salidas del agente
├── graficas/                     # Figuras PNG del reporte
├── capturas/                     # Capturas PNG de ejecución en consola
├── requirements.txt              # matplotlib, pandas, codecarbon
├── run_all.sh                    # Reproducción completa automatizada
└── run_tests.sh                  # Compilación y ejecución de pruebas unitarias
```

**Instrucciones exactas de reproducción:**

```bash
# 1. Instalar dependencias de Python
python -m pip install -r requirements.txt

# 2. Compilar el núcleo Java (en Windows PowerShell usar comillas en "-Dstdout.encoding=UTF-8")
mkdir -p out resultados graficas
javac -encoding UTF-8 -d out src/*.java

# 3. Ejecutar las 37 pruebas unitarias (corrección, oráculo, contraejemplo voraz y agente)
java -Dstdout.encoding=UTF-8 -cp out Tests

# 4. Ejecutar comparativo, caso correlacionado, optimización y escenarios del agente
java -Dstdout.encoding=UTF-8 -cp out Main experimento
java -Dstdout.encoding=UTF-8 -cp out Main correlacionado
java -Dstdout.encoding=UTF-8 -cp out Main optimizacion
java -Dstdout.encoding=UTF-8 -cp out Main agente

# 5. Ejecutar sostenibilidad (CodeCarbon por lotes), proxy teórico y generación de gráficas
python scripts/codecarbon_runner.py
python scripts/proxy_teorico.py
python scripts/graficas.py
```

---

### 4.2 Código fuente de las estrategias principales

A continuación se muestran los núcleos algorítmicos principales; el **código fuente íntegro** de todas las clases Java (`src/*.java`) y scripts de análisis en Python (`scripts/*.py`) se incluye en el **Anexo B**.

**`src/BacktrackingPoda.java` — Poda por cota superior fraccionaria y exploración:**

```java
/** Cota superior: llena lo que queda de mochila permitiendo fraccionar el último objeto. */
private long cota(int k, int restante) {
    double suma = 0;
    for (int j = k; j < n; j++) {
        if (w[j] <= restante) { restante -= w[j]; suma += v[j]; }
        else { suma += (double) v[j] * restante / w[j]; break; }
    }
    return (long) Math.floor(suma); // valores enteros -> el óptimo no puede superar el piso de la cota
}

private void bt(int k, int peso, int valor) {
    if (abortado) return;
    nodos++;
    if ((nodos & 4095) == 0 && System.nanoTime() > deadlineNs) { abortado = true; return; }
    if (valor > mejor) { mejor = valor; System.arraycopy(actual, 0, mejorSel, 0, n); }
    if (k == n) return;
    if (valor + cota(k, cap - peso) <= mejor) return; // PODA
    if (peso + w[k] <= cap) {
        actual[k] = true;
        bt(k + 1, peso + w[k], valor + v[k]);
        actual[k] = false;
    }
    bt(k + 1, peso, valor);
}
```

**`src/ProgramacionDinamica.java` — Llenado de tabla y reconstrucción óptima:**

```java
int[][] dp = new int[n + 1][W + 1];
for (int i = 1; i <= n; i++) {
    int wi = ins.pesos[i - 1], vi = ins.valores[i - 1];
    for (int c = 0; c <= W; c++) {
        dp[i][c] = dp[i - 1][c];
        if (c >= wi && dp[i - 1][c - wi] + vi > dp[i][c])
            dp[i][c] = dp[i - 1][c - wi] + vi;
        ops++;
    }
}
int c = W;
for (int i = n; i >= 1; i--) {
    if (dp[i][c] != dp[i - 1][c]) {
        r.seleccion[i - 1] = true;
        c -= ins.pesos[i - 1];
        r.peso += ins.pesos[i - 1];
    }
}
```

---

### 4.3 Optimización aplicada (Comparativa Antes vs. Después)

- **Problema detectado en Versión 1 (`BacktrackingSimple`):** la primera versión únicamente descartaba ramas cuando el peso acumulado ya superaba $W$ (`peso + pesos[i] <= capacidad`). Al explorar los objetos en el orden arbitrario de entrada y no estimar el potencial restante de cada rama, visitaba prácticamente todo el árbol factible: para $n = 30$ evaluó **1,241,692,647 nodos** en **7.80 segundos**.
- **Optimización aplicada en Versión 2 (`BacktrackingPoda`):**
  1. Reordenamiento previo por razón $v_i / w_i$ descendente con aritmética entera exacta (`Long.compare`), logrando que la primera hoja alcanzada ya sea una cota inferior muy cercana al óptimo.
  2. Poda inmediata mediante cota superior fraccionaria (`valor + cota(k, cap - peso) <= mejor`), descartando subárboles enteros incapaces de superar el mejor valor conocido.
  3. Verificación automática de equivalencia: en todos los tamaños de prueba (`n = 10, 15, 20, 25, 30`), el sistema verifica `simple.valor == poda.valor` confirmando que la optimización preserva el 100% de la corrección.

**Tabla Comparativa de Impacto (datos reales de `resultados/optimizacion.csv`):**

| Tamaño ($n$) | Tiempo v1.0 Sin Poda (ms) | Tiempo v2.0 Con Poda (ms) | Speedup / Mejora Tiempo | Nodos v1.0 Sin Poda | Nodos v2.0 Con Poda | Reducción de Nodos | Memoria v1.0 (KB) | Memoria v2.0 (KB) |
|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| **10** | 0.0070 | 0.0051 | **1.4×** (-27.14%) | 1,238 | 18 | -98.55% | 0.13 | 0.39 |
| **15** | 0.1764 | 0.0069 | **25.6×** (-96.09%) | 37,746 | 45 | -99.88% | 0.13 | 0.48 |
| **20** | 6.7071 | 0.0093 | **721.2×** (-99.86%) | 1,205,496 | 39 | -99.997% | 0.14 | 0.57 |
| **25** | 184.8887 | 0.0089 | **20,774×** (-99.995%) | 36,485,954 | 50 | -99.9999% | 0.16 | 0.69 |
| **30** | **7,799.9577** | **0.0169** | **461,536×** (-99.9998%) | **1,241,692,647** | **81** | **-99.999993%** | 0.16 | 0.75 |

El pequeño costo adicional de memoria en v2.0 (+0.59 KB en $n = 30$, debido al arreglo de índices ordenados) es despreciable frente a una reducción superior a cinco órdenes de magnitud en tiempo y siete órdenes de magnitud en nodos visitados.

![Optimización: tiempo antes vs después](../graficas/optimizacion_tiempo.png)
*Figura 4.1 — Comparación de tiempo de ejecución (escala logarítmica) entre `BacktrackingSimple` (antes) y `BacktrackingPoda` (después).*

![Optimización: nodos visitados antes vs después](../graficas/optimizacion_nodos.png)
*Figura 4.2 — Reducción exponencial en nodos visitados gracias al ordenamiento $v_i / w_i$ y la poda por cota superior.*

---

## Sección 5 — Módulo de Agente Basado en Reglas [Obligatorio]

### 5.1 Arquitectura y base de reglas explícitas

El componente `src/AgenteReglas.java` es 100% determinista, no utiliza modelos de lenguaje ni conexión a internet, y decide exclusivamente a partir de las métricas reales medidas por `Medidor` (`tiempoNs`, `memoriaBytes`, `valor`, `calidad`, `completo` y `garantizaOptimo`). Aplica seis reglas explícitas en orden estricto:

1. **Regla R0 (Validación de integridad):** si la instancia incumple el dominio matemático ($n < 1$, arreglos nulos o de distinta longitud, $w_i \le 0$, $v_i < 0$, $W < 0$) o si `memoriaMaxBytes <= 0`, rechaza la solicitud sin inventar recomendación y explica el motivo exacto.
2. **Regla R1 (Completitud):** descarta cualquier estrategia cuya ejecución se haya cortado por límite de tiempo (`completo == false`), pues no ofrece garantía sobre el resultado.
3. **Regla R2 (Restricción de memoria):** descarta las estrategias cuya memoria asignada medida excede `memoriaMaxBytes` e informa explícitamente el exceso en KB.
4. **Regla R3 (Optimalidad garantizada):** si `requiereOptimo == true`, descarta estrategias heurísticas (`!garantizaOptimo`) o con `calidad < 1.0`, y selecciona la candidata exacta de menor tiempo real medido.
5. **Regla R4 (Prioridad velocidad sobre precisión):** si `requiereOptimo == false`, acepta estrategias con `calidad >= UMBRAL_CALIDAD` ($0.95$) —incluyendo `Voraz`— y selecciona la más rápida medida.
6. **Regla R5 (Sin candidatas factibles):** si ninguna estrategia satisface las restricciones simultáneas, lo informa transparentemente devolviendo `estrategia = null`.

Además, cuando $n > 25$, Fuerza Bruta no se ejecuta (por crecimiento $2^n$) y el agente lo documenta en la explicación generada.

**Fragmento de implementación — `src/AgenteReglas.java`:**

```java
Resultado elegida = null;
for (Resultado r : metricas) {
    if (!r.completo) {                                                   // R1
        sb.append("  * Descartada por tiempo (incompleta): " + r.estrategia + "\n");
        continue;
    }
    if (r.memoriaBytes > memoriaMaxBytes) {                              // R2
        sb.append(String.format(Locale.US, "  * Descartada por memoria: %s (%.1f KB > %s)%n",
                r.estrategia, r.memoriaKb(), formatearMemoria(memoriaMaxBytes)));
        continue;
    }
    if (requiereOptimo) {                                                // R3
        if (!r.garantizaOptimo || r.calidad < 1.0) {
            sb.append(String.format(Locale.US,
                    "  * Descartada por optimalidad (R3): %s (calidad %s, garantía óptima=%s)%n",
                    r.estrategia, formatearCalidad(r.calidad), r.garantizaOptimo ? "sí" : "no"));
            continue;
        }
    } else {                                                             // R4
        if (r.calidad < UMBRAL_CALIDAD) {
            sb.append(String.format(Locale.US,
                    "  * Descartada por calidad (R4): %s (calidad %s < %.2f)%n",
                    r.estrategia, formatearCalidad(r.calidad), UMBRAL_CALIDAD));
            continue;
        }
    }
    if (elegida == null || r.tiempoNs < elegida.tiempoNs) elegida = r;
}
```

### 5.2 Pruebas de validación (Normal, Velocidad, Límite, Sin Candidatas e Inválidas)

Salida real generada por `java -Dstdout.encoding=UTF-8 -cp out Main agente` y almacenada en `resultados/agente_escenarios.txt`:

```text
=== ESCENARIO 1: NORMAL (n=50, se requiere óptimo garantizado, 256 MB) ===
Entrada: n=50, capacidad=361, requiere óptimo=sí, memoria máx=262144 KB.
Métricas medidas:
  - Backtracking con poda: 0.108 ms, 1.4 KB, valor 2104, calidad 1.0000
  - Programacion dinamica: 0.291 ms, 73.3 KB, valor 2104, calidad 1.0000
  - Voraz: 0.078 ms, 0.6 KB, valor 2095, calidad 0.9957 (heurística)
  - Fuerza bruta no se ejecutó: n > 25 (crecimiento 2^n).
  * Descartada por optimalidad (R3): Voraz (calidad 0.9957, garantía óptima=no)
RECOMENDACIÓN: Backtracking con poda. Cumple optimalidad garantizada (calidad 1.0000) y es la más rápida entre las candidatas (0.108 ms, 1.4 KB).

=== ESCENARIO 2: PRIORIDAD VELOCIDAD (regla R4, n=1000, requiere óptimo=no, 256 MB) ===
Entrada: n=1000, capacidad=7489, requiere óptimo=no, memoria máx=262144 KB.
Métricas medidas:
  - Backtracking con poda: 1.779 ms, 35.5 KB, valor 40888, calidad 1.0000
  - Programacion dinamica: 39.577 ms, 29307.7 KB, valor 40888, calidad 1.0000
  - Voraz: 1.369 ms, 21.8 KB, valor 40887, calidad 0.999976 (heurística)
  - Fuerza bruta no se ejecutó: n > 25 (crecimiento 2^n).
RECOMENDACIÓN: Voraz. Prioriza velocidad cumpliendo calidad >= 0.95 (calidad 0.999976) y es la más rápida entre las candidatas (1.369 ms, 21.8 KB).

=== ESCENARIO 3: LIMITE DE MEMORIA (n=1000, requiere óptimo=sí, memoria disponible 8 MB) ===
Entrada: n=1000, capacidad=7489, requiere óptimo=sí, memoria máx=8192 KB.
Métricas medidas:
  - Backtracking con poda: 1.466 ms, 35.5 KB, valor 40888, calidad 1.0000
  - Programacion dinamica: 33.679 ms, 29307.7 KB, valor 40888, calidad 1.0000
  - Voraz: 0.912 ms, 22.5 KB, valor 40887, calidad 0.999976 (heurística)
  - Fuerza bruta no se ejecutó: n > 25 (crecimiento 2^n).
  * Descartada por memoria: Programacion dinamica (29307.7 KB > 8192 KB)
  * Descartada por optimalidad (R3): Voraz (calidad 0.999976, garantía óptima=no)
RECOMENDACIÓN: Backtracking con poda. Cumple optimalidad garantizada (calidad 1.0000) y es la más rápida entre las candidatas (1.466 ms, 35.5 KB).

=== ESCENARIO 4: SIN CANDIDATAS (regla R5, n=1000, memoria disponible 64 bytes) ===
Entrada: n=1000, capacidad=7489, requiere óptimo=sí, memoria máx=64 bytes.
Métricas medidas:
  - Backtracking con poda: 1.866 ms, 35.5 KB, valor 40888, calidad 1.0000
  - Programacion dinamica: 41.312 ms, 29307.7 KB, valor 40888, calidad 1.0000
  - Voraz: 0.813 ms, 21.8 KB, valor 40887, calidad 0.999976 (heurística)
  - Fuerza bruta no se ejecutó: n > 25 (crecimiento 2^n).
  * Descartada por memoria: Backtracking con poda (35.5 KB > 64 bytes)
  * Descartada por memoria: Programacion dinamica (29307.7 KB > 64 bytes)
  * Descartada por memoria: Voraz (21.8 KB > 64 bytes)
RESULTADO: ninguna estrategia cumple las restricciones con los datos medidos.

=== ESCENARIO 5: INVALIDO (peso negativo) ===
ENTRADA INVALIDA: El peso del objeto 1 debe ser > 0.

=== ESCENARIO 6: INVALIDO (pesos nulos) ===
ENTRADA INVALIDA: Los arreglos de pesos y valores no pueden ser nulos.

=== ESCENARIO 7: INVALIDO (longitudes distintas) ===
ENTRADA INVALIDA: pesos y valores deben tener la misma longitud.

=== ESCENARIO 8: INVALIDO (memoria disponible <= 0) ===
ENTRADA INVALIDA: la memoria disponible debe ser > 0.
```

---

## Sección 6 — Evaluación Experimental y Escalabilidad

### 6.1 Diseño del experimento y entorno de pruebas

- **Hardware y entorno de pruebas:**
  - **Procesador:** 11th Gen Intel(R) Core(TM) i5-11320H @ 3.20GHz (4 núcleos físicos / 8 hilos lógicos).
  - **Memoria RAM:** 32 GB instalados (31.74 GB utilizables reportados por el sistema operativo).
  - **Sistema operativo:** Microsoft Windows 11 Pro (versión 10.0.26300).
  - **Runtime y librerías:** OpenJDK 21.0.13.1 (Temurin LTS), Python 3.13.15, `matplotlib 3.11.2`, `pandas 3.1.1`, `codecarbon 3.3.3`.
- **Metodología:**
  - **Reproducibilidad:** generador pseudoaleatorio con semilla fija `42`. Capacidad $W = \lfloor 0.5 \sum w_i \rfloor$, pesos $w_i \in [1, 30]$.
  - **Dos familias de instancias:**
    1. *Aleatorias no correlacionadas:* $v_i \in [1, 100]$, evaluadas en **6 tamaños crecientes** $n \in \{10, 20, 50, 100, 500, 1000\}$.
    2. *Fuertemente correlacionadas:* $v_i = 3w_i + 10$ (caso adverso clásico para la poda de *Branch & Bound*), evaluadas en **6 tamaños crecientes** $n \in \{10, 20, 25, 30, 40, 50\}$.
  - **Instrumentación:** calentamiento previo del compilador JIT de la JVM (`Experimento.calentar()`), mediana de **15 repeticiones** para estrategias rápidas y **3 repeticiones** para corridas exponenciales lentas; tiempo medido con `System.nanoTime()`, memoria determinista asignada por hilo vía `com.sun.management.ThreadMXBean.getThreadAllocatedBytes()`, y verificación de factibilidad en cada ejecución (`Medidor.verificar()`). Timeout de seguridad de 5,000 ms para estrategias exponenciales y tope `n <= 25` para Fuerza Bruta.

### 6.2 Resultados de tiempo de ejecución, memoria y calidad de solución

**Tabla 6.1 — Resultados en instancias aleatorias (`resultados/experimento.csv`):**

| Tamaño ($n$) | Capacidad ($W$) | Estrategia | Tiempo Mediano (ms) | Memoria Asignada (KB) | Operaciones | Valor Hallado | Calidad (% Óptimo) |
|---:|---:|---|---:|---:|---:|---:|---:|
| **10** | 62 | Fuerza bruta | 0.0222 | 0.09 | 1,024 | 388 | 100.00% |
| **10** | 62 | Backtracking con poda | 0.0049 | 0.39 | 18 | 388 | 100.00% |
| **10** | 62 | Programación dinámica | 0.0054 | 3.08 | 630 | 388 | 100.00% |
| **10** | 62 | Voraz | 0.0035 | 0.16 | 10 | 388 | 100.00% |
| **20** | 146 | Fuerza bruta | 86.9332 | 0.10 | 1,048,576 | 799 | 100.00% |
| **20** | 146 | Backtracking con poda | 0.0123 | 0.57 | 39 | 799 | 100.00% |
| **20** | 146 | Programación dinámica | 0.0917 | 12.67 | 2,940 | 799 | 100.00% |
| **20** | 146 | Voraz | 0.0060 | 0.21 | 20 | 799 | 100.00% |
| **50** | 361 | Backtracking con poda | 0.0324 | 1.38 | 93 | 2,104 | 100.00% |
| **50** | 361 | Programación dinámica | 0.1517 | 73.27 | 18,100 | 2,104 | 100.00% |
| **50** | 361 | Voraz | 0.0266 | 0.60 | 50 | 2,095 | 99.57% |
| **100** | 780 | Backtracking con poda | 0.0663 | 2.39 | 148 | 4,159 | 100.00% |
| **100** | 780 | Programación dinámica | 0.4289 | 310.70 | 78,100 | 4,159 | 100.00% |
| **100** | 780 | Voraz | 0.0714 | 0.94 | 100 | 4,159 | 100.00% |
| **500** | 3,692 | Backtracking con poda | 0.5377 | 16.44 | 839 | 20,673 | 100.00% |
| **500** | 3,692 | Programación dinámica | 3.6100 | 7,239.65 | 1,846,500 | 20,673 | 100.00% |
| **500** | 3,692 | Voraz | 0.2019 | 9.52 | 500 | 20,672 | 99.995% |
| **1,000** | 7,489 | Backtracking con poda | 1.4067 | 35.51 | 1,347 | 40,888 | 100.00% |
| **1,000** | 7,489 | Programación dinámica | 15.4933 | 29,307.70 | 7,490,000 | 40,888 | 100.00% |
| **1,000** | 7,489 | Voraz | 0.9031 | 21.76 | 1,000 | 40,887 | 99.998% |

**Tabla 6.2 — Resultados en instancias fuertemente correlacionadas $v_i = 3w_i + 10$ (`resultados/correlacionado.csv`):**

| Tamaño ($n$) | Capacidad ($W$) | Estrategia | Tiempo Mediano (ms) | Memoria (KB) | Operaciones | Valor Hallado | Calidad (% Óptimo) |
|---:|---:|---|---:|---:|---:|---:|---:|
| **10** | 72 | Fuerza bruta | 0.0220 | 0.09 | 1,024 | 276 | 100.00% |
| **10** | 72 | Backtracking con poda | 0.0173 | 0.39 | 113 | 276 | 100.00% |
| **10** | 72 | Programación dinámica | 0.0060 | 3.51 | 730 | 276 | 100.00% |
| **10** | 72 | Voraz | 0.0035 | 0.16 | 10 | 222 | **80.43%** |
| **25** | 171 | Fuerza bruta | 2,857.5897 | 0.11 | 33,554,432 | 693 | 100.00% |
| **25** | 171 | Backtracking con poda | 0.0239 | 0.69 | 135 | 693 | 100.00% |
| **25** | 171 | Programación dinámica | 0.1235 | 18.10 | 4,300 | 693 | 100.00% |
| **25** | 171 | Voraz | 0.0105 | 0.24 | 25 | 672 | 96.97% |
| **30** | 210 | Backtracking con poda | 0.2806 | 0.75 | 4,918 | 840 | 100.00% |
| **30** | 210 | Programación dinámica | 0.1539 | 26.41 | 6,330 | 840 | 100.00% |
| **30** | 210 | Voraz | 0.0076 | 0.26 | 30 | 780 | **92.86%** |
| **50** | 361 | Backtracking con poda | **4.8619** | 1.38 | **103,358** | 1,433 | 100.00% |
| **50** | 361 | Programación dinámica | **0.0554** | 73.27 | **18,100** | 1,433 | 100.00% |
| **50** | 361 | Voraz | 0.0342 | 0.60 | 50 | 1,373 | 95.81% |

**Hallazgo clave:** En datos aleatorios (`Tabla 6.1`), `Backtracking con poda` supera a `Programación dinámica` tanto en tiempo (`1.41 ms` vs `15.49 ms` en $n=1000$) como en memoria (`35.5 KB` vs `29.3 MB`, una reducción de **825×**). Sin embargo, en instancias fuertemente correlacionadas (`Tabla 6.2`), las razones $v_i / w_i$ se vuelven casi idénticas, la cota fraccionaria pierde poder de poda y `Backtracking con poda` se dispara a `103,358` nodos (`4.86 ms`) ya en $n=50$, donde `Programación dinámica` resuelve exactamente en apenas `0.055 ms` (**88× más rápido**) porque su costo $\Theta(n \cdot W)$ es insensible a la correlación de valores. Además, `Voraz` cae hasta `80.43%` de calidad en $n=10$ y `92.86%` en $n=30$, demostrando por qué no debe usarse cuando se requiere optimalidad garantizada.

### 6.3 Gráficas de escalabilidad

![Tiempo vs n — datos aleatorios](../graficas/tiempo_aleatorio.png)
*Figura 6.1 — Tiempo de ejecución (ms, escala logarítmica) vs. tamaño de entrada $n$ en instancias aleatorias. Se aprecia la explosión exponencial de Fuerza Bruta frente al crecimiento controlado de PD, Backtracking con poda y Voraz.*

![Memoria vs n — datos aleatorios](../graficas/memoria_aleatorio.png)
*Figura 6.2 — Memoria asignada (KB, escala logarítmica) vs. $n$. La tabla $O(n \cdot W)$ de Programación Dinámica alcanza ~29.3 MB en $n = 1{,}000$, mientras que Backtracking y Voraz permanecen en decenas de KB ($O(n)$).*

![Tiempo vs n — datos correlacionados](../graficas/tiempo_correlacionado.png)
*Figura 6.3 — Tiempo de ejecución en instancias fuertemente correlacionadas ($v_i = 3w_i + 10$), donde Backtracking con poda supera el tiempo de Programación Dinámica a partir de $n = 30$.*

![Operaciones vs n — datos correlacionados](../graficas/ops_correlacionado.png)
*Figura 6.4 — Crecimiento de nodos visitados en Backtracking con poda frente a celdas calculadas en PD bajo datos correlacionados.*

---

## Sección 7 — Sostenibilidad Computacional (Green Algorithms)

### 7.1 Medición real de emisiones con CodeCarbon

Se instrumentó la ejecución mediante `OfflineEmissionsTracker` de **CodeCarbon v3.3.3** configurado para la matriz eléctrica de **México (`MEX`)** sobre el equipo descrito en la Sección 6.1 (`Intel Core i5-11320H`, 31.74 GB RAM, Windows 11). Para obtener lecturas estables por encima del ruido del sistema operativo y amortizar el arranque de la JVM, cada configuración se ejecutó en un **lote continuo dentro del mismo proceso** (`java -cp out Main batch <estrategia> <n> <iteraciones>`), normalizando posteriormente energía y emisiones por cada **1,000 ejecuciones** para permitir una comparación directa.

**Tabla 7.1 — Medición empírica con CodeCarbon (`resultados/codecarbon_por_estrategia.csv`):**

| Estrategia | $n$ | Iteraciones del lote | Duración Lote (s) | Energía / 1,000 ejec. (kWh) | Emisiones / 1,000 ejec. ($\text{g CO}_2\text{e}$) |
|---|---:|---:|---:|---:|---:|
| **Fuerza bruta** | 10 | 10,000 | 1.277 | $8.67 \times 10^{-7}$ | $4.11 \times 10^{-4}$ |
| **Fuerza bruta** | 20 | 40 | 11.398 | $2.59 \times 10^{-3}$ | **$1.2277$** |
| **Backtracking con poda** | 10 | 20,000 | 0.357 | $1.70 \times 10^{-7}$ | $8.07 \times 10^{-5}$ |
| **Backtracking con poda** | 20 | 15,000 | 0.562 | $3.45 \times 10^{-7}$ | $1.64 \times 10^{-4}$ |
| **Backtracking con poda** | 50 | 8,000 | 0.352 | $4.00 \times 10^{-7}$ | $1.90 \times 10^{-4}$ |
| **Backtracking con poda** | 100 | 6,000 | 0.514 | $8.43 \times 10^{-7}$ | $3.99 \times 10^{-4}$ |
| **Backtracking con poda** | 500 | 1,500 | 0.714 | $4.44 \times 10^{-6}$ | $2.10 \times 10^{-3}$ |
| **Backtracking con poda** | 1,000 | 1,000 | 1.237 | $1.13 \times 10^{-5}$ | **$5.36 \times 10^{-3}$** |
| **Programación dinámica** | 10 | 15,000 | 0.218 | $1.33 \times 10^{-7}$ | $6.28 \times 10^{-5}$ |
| **Programación dinámica** | 20 | 8,000 | 0.293 | $3.17 \times 10^{-7}$ | $1.50 \times 10^{-4}$ |
| **Programación dinámica** | 50 | 2,000 | 0.258 | $1.10 \times 10^{-6}$ | $5.24 \times 10^{-4}$ |
| **Programación dinámica** | 100 | 1,000 | 0.356 | $2.98 \times 10^{-6}$ | $1.41 \times 10^{-3}$ |
| **Programación dinámica** | 500 | 200 | 0.950 | $4.36 \times 10^{-5}$ | $2.06 \times 10^{-2}$ |
| **Programación dinámica** | 1,000 | 100 | 1.631 | $1.41 \times 10^{-4}$ | **$6.68 \times 10^{-2}$** |
| **Voraz** | 10 | 30,000 | 0.220 | $6.56 \times 10^{-8}$ | $3.11 \times 10^{-5}$ |
| **Voraz** | 20 | 20,000 | 0.181 | $7.97 \times 10^{-8}$ | $3.78 \times 10^{-5}$ |
| **Voraz** | 50 | 15,000 | 0.363 | $2.24 \times 10^{-7}$ | $1.06 \times 10^{-4}$ |
| **Voraz** | 100 | 10,000 | 0.440 | $4.16 \times 10^{-7}$ | $1.97 \times 10^{-4}$ |
| **Voraz** | 500 | 3,000 | 0.693 | $2.28 \times 10^{-6}$ | $1.08 \times 10^{-3}$ |
| **Voraz** | 1,000 | 1,500 | 0.637 | $3.93 \times 10^{-6}$ | **$1.86 \times 10^{-3}$** |

![Emisiones estimadas vs n (CodeCarbon)](../graficas/sostenibilidad_emisiones.png)
*Figura 7.1 — Emisiones estimadas por cada 1,000 ejecuciones ($\text{g CO}_2\text{e}$, escala log-log) medidas con CodeCarbon por estrategia y tamaño.*

### 7.2 Estimación teórica simplificada (Proxy de operaciones)

De manera independiente del hardware, el script `scripts/proxy_teorico.py` calcula el orden de operaciones elementales teórico $N_{\text{op}}$: $n \cdot 2^n$ (Fuerza Bruta), $2^n$ (peor caso Backtracking), $n \cdot W$ (Programación Dinámica) y $n \log_2 n$ (Voraz), y lo compara con las operaciones medidas en `resultados/proxy_teorico.csv`:

| $n$ | Estrategia | $\log_{10}(N_{\text{op, teórico}})$ | Operaciones Medidas | $\log_{10}(\text{Ratio vs PD})$ |
|---:|---|---:|---:|---:|
| **20** | Fuerza bruta | 7.32 | 1,048,576 | +3.86 |
| **20** | Backtracking con poda *(peor caso $2^n$)* | 6.02 | 39 | +2.56 |
| **20** | Programación dinámica | 3.47 | 2,940 | 0.00 |
| **20** | Voraz | 1.94 | 20 | -1.53 |
| **100** | Backtracking con poda *(peor caso $2^n$)* | 30.10 | 148 | +25.21 |
| **100** | Programación dinámica | 4.89 | 78,100 | 0.00 |
| **100** | Voraz | 2.82 | 100 | -2.07 |
| **1,000** | Backtracking con poda *(peor caso $2^n$)* | 301.03 | 1,347 | +294.16 |
| **1,000** | Programación dinámica | 6.87 | 7,490,000 | 0.00 |
| **1,000** | Voraz | 4.00 | 1,000 | -2.88 |

**Razones de eficiencia teórica destacadas:**
- En $n = 20$ ($W = 146$): Fuerza Bruta requiere $N_{\text{op}} = 20 \cdot 2^{20} \approx 2.10 \times 10^7$ operaciones frente a $2{,}920$ de Programación Dinámica (**factor $7{,}182\times$**), lo que se refleja directamente en CodeCarbon: Fuerza Bruta emitió **$8{,}158\times$ más $\text{CO}_2\text{e}$** que PD (`1.2277 g` vs `1.50e-4 g` por 1,000 ejecuciones).
- En $n = 1{,}000$ ($W = 7{,}489$): PD requiere $7.49 \times 10^6$ operaciones frente a $1{,}000 \cdot \log_2(1{,}000) \approx 9.97 \times 10^3$ de Voraz (**factor $751\times$**), traduciéndose en un ahorro energético real de **35.9×** en CodeCarbon (`6.68e-2 g` en PD vs `1.86e-3 g` en Voraz).

### 7.3 Reflexión crítica sobre eficiencia energética

Los resultados de la medición doble confirman los principios fundamentales de *Green Algorithms* (Lannelongue et al., 2021):

1. **La eficiencia algorítmica domina sobre el hardware:** pasar de Fuerza Bruta a Programación Dinámica o Backtracking con poda en $n = 20$ reduce las emisiones en **casi cuatro órdenes de magnitud** sin cambiar de procesador. Ninguna mejora de eficiencia energética en hardware compensa una complejidad exponencial $O(n \cdot 2^n)$.
2. **Memoria y energía están acopladas:** en $n = 1{,}000$, Programación Dinámica asigna `29.3 MB` por ejecución y emite **12.5× más $\text{CO}_2\text{e}$** que Backtracking con poda (`35.5 KB`) y **35.9× más** que Voraz (`21.8 KB`), reflejando el costo energético del tráfico de memoria RAM y recolecciones de basura (GC).
3. **Complementariedad entre proxy teórico y medición empírica:** el proxy de peor caso predice con exactitud la brecha entre Fuerza Bruta, PD y Voraz, pero sobreestima enormemente a Backtracking con poda en instancias aleatorias ($2^{1000}$ teórico vs `1,347` nodos medidos). Por ello, la **medición doble** (análisis asintótico + CodeCarbon real) es indispensable para tomar decisiones sostenibles: usar *Backtracking con poda* en datos aleatorios cuando se requiere exactitud, *Programación Dinámica* cuando hay correlación fuerte y $W$ moderado, y *Voraz* cuando se tolera $< 5\%$ de margen subóptimo y se busca minimizar la huella de carbono.

---

## Sección 8 — Módulo de IA Generativa [Opcional / Crédito Extra]

**Estado:** No aplica — el equipo implementó únicamente el **Agente Basado en Reglas obligatorio** documentado en la Sección 5, manteniendo el 100% de la toma de decisiones determinista y reproducible sin dependencia de modelos de lenguaje ni servicios externos.

---

## Sección 9 — Limitaciones, Ética Algorítmica y Conclusiones

### 9.1 Limitaciones encontradas y ética algorítmica

- **Limitaciones técnicas:**
  1. **Restricción de pesos enteros en Programación Dinámica:** la matriz `dp[n+1][W+1]` exige capacidades y pesos enteros positivos; si $W$ crece a millones (p. ej. gramos o centavos sin escalar), la memoria $O(n \cdot W)$ agota la RAM disponible aunque $n$ sea pequeño.
  2. **Degradación de la poda en instancias correlacionadas:** como se demostró en la Tabla 6.2, cuando $v_i \approx a \cdot w_i + b$, la cota fraccionaria deja de podar eficazmente y Backtracking tiende a su peor caso exponencial, requiriendo el límite de tiempo de seguridad (`5000 ms`).
  3. **Costo de `cota()` en Backtracking:** la función de cota recorre linealmente los elementos restantes ($O(n)$ por nodo); podría acelerarse en futuras versiones con arreglos de sumas prefijas y búsqueda binaria ($O(\log n)$ por nodo).
  4. **Granularidad de CodeCarbon en algoritmos de microsegundos:** las corridas individuales en Java están dominadas por el arranque de la JVM; fue necesario instrumentar lotes continuos (`Main batch`) para aislar el consumo algorítmico real.
- **Consideraciones de ética algorítmica:**
  - En escenarios reales de asignación de recursos limitados (distribución de suministros médicos, paquetes de emergencia, becas o presupuestos públicos), **maximizar únicamente la función de utilidad agregada $\sum v_i x_i$ puede introducir sesgos sistemáticos**. Por ejemplo, tanto el óptimo exacto como la heurística voraz tienden a favorecer elementos pequeños con alta razón valor/peso y pueden excluir de forma recurrente solicitudes "pesadas" pero socialmente críticas (p. ej., equipamiento hospitalario voluminoso o atención a comunidades remotas con mayor costo logístico).
  - Para un despliegue responsable en producción, el modelo debe incorporar **restricciones de equidad y prioridad mínima** (elementos obligatorios con $x_i = 1$ o cuotas mínimas por región/grupo vulnerable) y mantener **trazabilidad transparente** de las reglas de decisión —precisamente una ventaja ética del Agente Basado en Reglas de la Sección 5, cuyas decisiones son 100% auditables frente a cajas negras opacas.

### 9.2 Conclusiones individuales

- **Montoya Luna Victor Jonathan — Líder de Modelado y Análisis:** Formalizar el problema de la mochila 0/1 desde sus entradas, restricciones binarias y función objetivo hasta las cotas asintóticas de cada estrategia me permitió comprobar que el análisis teórico no es un ejercicio aislado, sino una herramienta directa para predecir el comportamiento real del sistema. Contrastar el crecimiento exponencial $\Theta(n \cdot 2^n)$ de Fuerza Bruta frente a la complejidad pseudo-polinomial $\Theta(n \cdot W)$ de Programación Dinámica y la cota $O(n \log n)$ de la heurística Voraz dejó claro por qué ninguna estrategia domina en todos los escenarios: mientras la poda hace viable al Backtracking en instancias aleatorias, los casos fuertemente correlacionados evidencian su peor caso teórico y justifican contar con alternativas fundamentadas matemáticamente.
- **De la Vega Francisco Alejandro — Implementación:** Trasladar los pseudocódigos a una arquitectura modular en Java 21 (`Estrategia`, `Instancia`, `Resultado`) me enseñó que los detalles de implementación impactan tanto en la corrección como en el rendimiento medido. Usar máscaras de bits de 64 bits en Fuerza Bruta para evitar asignar objetos innecesarios, ordenar por razón valor/peso mediante comparación cruzada entera sin errores de punto flotante y reconstruir el vector binario exacto desde la tabla de Programación Dinámica exigió cuidar cada caso límite; además, construir las pruebas unitarias con Fuerza Bruta como oráculo y el contraejemplo subóptimo de Voraz dio respaldo verificable a todos los resultados del reporte.
- **Del Ángel Enríquez Oscar — Optimización y Agente:** Al desarrollar e integrar las mejoras de optimización y el módulo de decisión, comprobé que optimizar un algoritmo marca una diferencia crítica en la práctica: al ordenar por densidad y aplicar la cota superior fraccionaria al Backtracking, los nodos explorados en $n = 30$ bajaron de más de mil millones a apenas 81, reduciendo el tiempo de 7,799.96 ms a 0.0169 ms y permitiendo resolver instancias aleatorias de $n = 1{,}000$ en apenas 1.41 ms con solo 35.5 KB (frente a los 28.6 MB / 29,307.7 KB de Programación Dinámica). Asimismo, programar por primera vez un agente basado en reglas (R0 a R5) me permitió entender cuántas validaciones matemáticas, de memoria y de límites deben evaluarse para garantizar una recomendación automatizada confiable, especialmente en casos difíciles como los datos correlacionados donde la poda pierde eficiencia y conviene cambiar de estrategia.
- **Rodriguez Monroy Julio Armando — Experimentación y Sostenibilidad:** Instrumentar el sistema con `ThreadMXBean` y CodeCarbon permitió contrastar la teoría algorítmica con el comportamiento real en hardware. Mientras la complejidad asintótica y el conteo de operaciones evidencian el salto de explorar todo el espacio de búsqueda frente a podar ramas o reutilizar subproblemas, `ThreadMXBean` mostró el costo práctico de memoria de cada enfoque y CodeCarbon aterrizó ese esfuerzo en consumo energético real, reforzando la idea de *Green Algorithms* de que elegir bien la estrategia y acotar entradas innecesarias reduce cómputo y huella ambiental sin sacrificar exactitud.

---

## Sección 10 — Referencias

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.). MIT Press.
2. Kellerer, H., Pferschy, U., & Pisinger, D. (2004). *Knapsack Problems*. Springer-Verlag Berlin Heidelberg. https://doi.org/10.1007/978-3-540-24777-7
3. Lannelongue, L., Grealey, J., & Inouye, M. (2021). Green Algorithms: Quantifying the Carbon Footprint of Computation. *Advanced Science*, 8(12), 2100707. https://doi.org/10.1002/advs.202100707
4. Courty, B., Schmidt, V., Luccioni, S., Goyal-Kamal, MarionCoutarel, Feld, B., Lecourt, J., LiamConnell, SabAmine, Inimaz, supatomic, Léval, M., Blanche, L., Cruveiller, A., ouminasara, Zhao, F., Joshi, A., Bogroff, A., de Lavoreille, H., … & Laskaris, N. (2024). *CodeCarbon: Track emissions from Compute and recommend ways to reduce their impact on the environment* (v3.3.3). https://github.com/mlco2/codecarbon
5. Oracle / OpenJDK. (2024). *Java Platform, Standard Edition 21 API Specification — `System.nanoTime()` and `com.sun.management.ThreadMXBean`*. https://docs.oracle.com/en/java/javase/21/docs/api/

---

## Anexo A — Guía de Orden para la Exposición Oral (~15 min)

Cumpliendo la **regla de orden obligatoria** de la Sección 11 de la Especificación (cubrir modelado y análisis de complejidad antes de presentar el módulo de reglas):

1. **Minutos 0–3 — Modelado formal (Opción B):** entradas, salidas, restricciones, función objetivo y estructuras de datos.
2. **Minutos 3–7 — Estrategias y análisis de complejidad:** Fuerza Bruta $\Theta(n \cdot 2^n)$, Backtracking con poda, Programación Dinámica $\Theta(n \cdot W)$ y Voraz $O(n \log n)$ con su contraejemplo de sub-optimalidad.
3. **Minutos 7–11 — Evaluación experimental, optimización y sostenibilidad:** gráficas aleatorias vs. correlacionadas, mejora de $461{,}536\times$ en $n = 30$, medición doble (CodeCarbon por lotes + proxy teórico) y *Green Algorithms*.
4. **Minutos 11–14 — Demostración del Agente Basado en Reglas:** reglas R0–R5, escenarios en vivo (`Main agente`) y por qué se descarta PD por memoria (R2) o Voraz cuando se exige óptimo (R3) vs. recomendación de Voraz priorizando velocidad (R4).
5. **Minutos 14–15 — Limitaciones, ética algorítmica y cierre.**

---

## Anexo B — Código Fuente Completo del Proyecto

Se presenta el código fuente íntegro y comentado de los módulos implementados en Java (`src/*.java`) y los scripts de sostenibilidad, estimación teórica y visualización en Python (`scripts/*.py`).

### B.1 Núcleo algorítmico, medición, agente y pruebas (`src/*.java`)

#### `src/Instancia.java`

```java
import java.util.Random;

/** Instancia del problema de la mochila 0/1: n objetos, cada uno con peso y valor, y una capacidad W. */
public class Instancia {
    public final int n;
    public final int capacidad;
    public final int[] pesos;
    public final int[] valores;

    /** Valida la entrada (los casos inválidos lanzan IllegalArgumentException con un mensaje claro). */
    public Instancia(int[] pesos, int[] valores, int capacidad) {
        if (pesos == null || valores == null)
            throw new IllegalArgumentException("Los arreglos de pesos y valores no pueden ser nulos.");
        if (pesos.length == 0)
            throw new IllegalArgumentException("Se requiere al menos un objeto (n >= 1).");
        if (pesos.length != valores.length)
            throw new IllegalArgumentException("pesos y valores deben tener la misma longitud.");
        if (capacidad < 0)
            throw new IllegalArgumentException("La capacidad no puede ser negativa.");
        for (int i = 0; i < pesos.length; i++) {
            if (pesos[i] <= 0) throw new IllegalArgumentException("El peso del objeto " + i + " debe ser > 0.");
            if (valores[i] < 0) throw new IllegalArgumentException("El valor del objeto " + i + " no puede ser negativo.");
        }
        this.n = pesos.length;
        this.capacidad = capacidad;
        this.pesos = pesos.clone();
        this.valores = valores.clone();
    }

    /** Genera una instancia reproducible (misma semilla = mismos datos). Capacidad = 50% del peso total. */
    public static Instancia aleatoria(int n, long semilla) {
        Random r = new Random(semilla);
        int[] p = new int[n], v = new int[n];
        int suma = 0;
        for (int i = 0; i < n; i++) {
            p[i] = 1 + r.nextInt(30);
            v[i] = 1 + r.nextInt(100);
            suma += p[i];
        }
        return new Instancia(p, v, Math.max(1, suma / 2));
    }

    /** Instancia "fuertemente correlacionada" (valor = 3*peso + 10): el caso difícil para la poda por cota. */
    public static Instancia correlacionada(int n, long semilla) {
        Random r = new Random(semilla);
        int[] p = new int[n], v = new int[n];
        int suma = 0;
        for (int i = 0; i < n; i++) { p[i] = 1 + r.nextInt(30); v[i] = 3 * p[i] + 10; suma += p[i]; }
        return new Instancia(p, v, Math.max(1, suma / 2));
    }
}
```

#### `src/Resultado.java`

```java
/** Resultado de ejecutar una estrategia: solución + métricas medidas. */
public class Resultado {
    public final String estrategia;
    public int valor;                 // valor total de los objetos elegidos
    public int peso;                  // peso total de los objetos elegidos
    public boolean[] seleccion;       // seleccion[i] = true si el objeto i va en la mochila
    public long tiempoNs;             // tiempo de ejecución
    public long memoriaBytes;         // bytes asignados por el hilo durante la ejecución
    public long operaciones;          // unidad natural: subconjuntos (FB), nodos (BT), celdas de tabla (DP)
    public boolean completo = true;   // false si se cortó por límite de tiempo (no se garantiza óptimo)
    public boolean garantizaOptimo = true; // false para heurísticas como Voraz
    public double calidad = Double.NaN; // valor / mejor valor conocido (1.0 = óptimo)

    public Resultado(String estrategia) { this.estrategia = estrategia; }

    public double tiempoMs()  { return tiempoNs / 1e6; }
    public double memoriaKb() { return memoriaBytes / 1024.0; }

    @Override public String toString() {
        return String.format(java.util.Locale.US,
                "%-28s valor=%-6d peso=%-6d t=%10.3f ms  mem=%10.1f KB  ops=%-12d calidad=%.4f%s",
                estrategia, valor, peso, tiempoMs(), memoriaKb(), operaciones, calidad,
                completo ? "" : "  [CORTADO POR TIEMPO]");
    }
}
```

#### `src/Estrategia.java`

```java
/** Contrato común de todas las estrategias: reciben una instancia y devuelven una solución. */
public interface Estrategia {
    String nombre();
    Resultado resolver(Instancia ins);
    /** Indica si la estrategia garantiza teóricamente el óptimo global (false para heurísticas). */
    default boolean garantizaOptimo() { return true; }
}
```

#### `src/FuerzaBruta.java`

```java
/**
 * ALGORITMO BASE. Evalúa los 2^n subconjuntos usando una máscara de bits.
 * Tiempo: O(n * 2^n). Espacio: O(n). Solo es viable para n pequeño.
 */
public class FuerzaBruta implements Estrategia {
    public static final int LIMITE_N = 25;   // 2^25 ya es ~33 millones de subconjuntos

    public String nombre() { return "Fuerza bruta"; }

    public Resultado resolver(Instancia ins) {
        if (ins.n > LIMITE_N)
            throw new IllegalArgumentException("Fuerza bruta no es viable para n > " + LIMITE_N);
        Resultado r = new Resultado(nombre());
        long mejorMask = 0; int mejorV = 0; long ops = 0;
        long total = 1L << ins.n;
        for (long mask = 0; mask < total; mask++) {
            int p = 0, v = 0;
            for (int i = 0; i < ins.n; i++)
                if (((mask >> i) & 1L) == 1L) { p += ins.pesos[i]; v += ins.valores[i]; }
            ops++;
            if (p <= ins.capacidad && v > mejorV) { mejorV = v; mejorMask = mask; }
        }
        r.seleccion = new boolean[ins.n];
        for (int i = 0; i < ins.n; i++) {
            r.seleccion[i] = ((mejorMask >> i) & 1L) == 1L;
            if (r.seleccion[i]) r.peso += ins.pesos[i];
        }
        r.valor = mejorV;
        r.operaciones = ops;
        return r;
    }
}
```

#### `src/BacktrackingSimple.java`

```java
/**
 * Backtracking SIN poda por cota (VERSIÓN INICIAL, base para la comparación antes/después).
 * Solo descarta ramas que ya exceden la capacidad. Peor caso: O(2^n).
 */
public class BacktrackingSimple implements Estrategia {
    private final long limiteMs;
    private Instancia ins; private Resultado res;
    private boolean[] actual; private int mejor; private long nodos; private long deadlineNs; private boolean abortado;

    public BacktrackingSimple(long limiteMs) { this.limiteMs = limiteMs; }
    public String nombre() { return "Backtracking (sin poda)"; }

    public Resultado resolver(Instancia ins) {
        this.ins = ins; res = new Resultado(nombre());
        actual = new boolean[ins.n]; res.seleccion = new boolean[ins.n];
        mejor = 0; nodos = 0; abortado = false;
        deadlineNs = System.nanoTime() + limiteMs * 1_000_000L;
        bt(0, 0, 0);
        for (int i = 0; i < ins.n; i++) if (res.seleccion[i]) res.peso += ins.pesos[i];
        res.valor = mejor; res.operaciones = nodos; res.completo = !abortado;
        return res;
    }

    private void bt(int i, int peso, int valor) {
        if (abortado) return;
        nodos++;
        if ((nodos & 4095) == 0 && System.nanoTime() > deadlineNs) { abortado = true; return; }
        if (valor > mejor) { mejor = valor; System.arraycopy(actual, 0, res.seleccion, 0, ins.n); }
        if (i == ins.n) return;
        if (peso + ins.pesos[i] <= ins.capacidad) {          // rama "tomar"
            actual[i] = true;
            bt(i + 1, peso + ins.pesos[i], valor + ins.valores[i]);
            actual[i] = false;
        }
        bt(i + 1, peso, valor);                               // rama "no tomar"
    }
}
```

#### `src/BacktrackingPoda.java`

```java
import java.util.Arrays;

/**
 * ESTRATEGIA 1 (Unidad 2) + OPTIMIZACIÓN: Backtracking con poda por cota superior.
 * Mejoras sobre BacktrackingSimple:
 *   1) Ordena los objetos por valor/peso descendente (la primera rama ya es la solución voraz -> buen "mejor" inicial).
 *   2) Poda: si valor_actual + cota(mochila fraccionaria) <= mejor, la rama no puede mejorar -> se descarta.
 * Sigue siendo O(2^n) en el peor caso, pero en la práctica poda la gran mayoría del árbol.
 */
public class BacktrackingPoda implements Estrategia {
    private final long limiteMs;
    private int n, cap; private int[] w, v, idx;
    private boolean[] actual, mejorSel; private int mejor; private long nodos, deadlineNs; private boolean abortado;

    public BacktrackingPoda(long limiteMs) { this.limiteMs = limiteMs; }
    public String nombre() { return "Backtracking con poda"; }

    public Resultado resolver(Instancia ins) {
        n = ins.n; cap = ins.capacidad;
        Integer[] orden = new Integer[n];
        for (int i = 0; i < n; i++) orden[i] = i;
        // ordenar por razón valor/peso descendente (comparación cruzada, sin decimales)
        Arrays.sort(orden, (a, b) -> Long.compare((long) ins.valores[b] * ins.pesos[a], (long) ins.valores[a] * ins.pesos[b]));
        idx = new int[n]; w = new int[n]; v = new int[n];
        for (int k = 0; k < n; k++) { idx[k] = orden[k]; w[k] = ins.pesos[idx[k]]; v[k] = ins.valores[idx[k]]; }

        actual = new boolean[n]; mejorSel = new boolean[n];
        mejor = 0; nodos = 0; abortado = false;
        deadlineNs = System.nanoTime() + limiteMs * 1_000_000L;
        bt(0, 0, 0);

        Resultado r = new Resultado(nombre());
        r.seleccion = new boolean[n];
        for (int k = 0; k < n; k++) if (mejorSel[k]) { r.seleccion[idx[k]] = true; r.peso += w[k]; }
        r.valor = mejor; r.operaciones = nodos; r.completo = !abortado;
        return r;
    }

    /** Cota superior: llena lo que queda de mochila permitiendo fraccionar el último objeto. */
    private long cota(int k, int restante) {
        double suma = 0;
        for (int j = k; j < n; j++) {
            if (w[j] <= restante) { restante -= w[j]; suma += v[j]; }
            else { suma += (double) v[j] * restante / w[j]; break; }
        }
        return (long) Math.floor(suma);   // valores enteros -> el óptimo no puede superar el piso de la cota
    }

    private void bt(int k, int peso, int valor) {
        if (abortado) return;
        nodos++;
        if ((nodos & 4095) == 0 && System.nanoTime() > deadlineNs) { abortado = true; return; }
        if (valor > mejor) { mejor = valor; System.arraycopy(actual, 0, mejorSel, 0, n); }
        if (k == n) return;
        if (valor + cota(k, cap - peso) <= mejor) return;      // PODA
        if (peso + w[k] <= cap) {
            actual[k] = true;
            bt(k + 1, peso + w[k], valor + v[k]);
            actual[k] = false;
        }
        bt(k + 1, peso, valor);
    }
}
```

#### `src/ProgramacionDinamica.java`

```java
/**
 * ESTRATEGIA 2 (Unidad 3): Programación dinámica para la mochila 0/1.
 * dp[i][c] = mejor valor usando los primeros i objetos con capacidad c.
 *   dp[i][c] = max( dp[i-1][c],  dp[i-1][c - w_i] + v_i )   (si c >= w_i)
 * Tiempo: O(n*W). Espacio: O(n*W) (se guarda la tabla completa para reconstruir la solución).
 * Es pseudo-polinomial: depende del valor numérico de W, no solo de n.
 */
public class ProgramacionDinamica implements Estrategia {
    public String nombre() { return "Programacion dinamica"; }

    public Resultado resolver(Instancia ins) {
        int n = ins.n, W = ins.capacidad;
        int[][] dp = new int[n + 1][W + 1];
        long ops = 0;
        for (int i = 1; i <= n; i++) {
            int wi = ins.pesos[i - 1], vi = ins.valores[i - 1];
            for (int c = 0; c <= W; c++) {
                dp[i][c] = dp[i - 1][c];
                if (c >= wi && dp[i - 1][c - wi] + vi > dp[i][c]) dp[i][c] = dp[i - 1][c - wi] + vi;
                ops++;
            }
        }
        Resultado r = new Resultado(nombre());
        r.seleccion = new boolean[n];
        int c = W;
        for (int i = n; i >= 1; i--) {                 // reconstrucción hacia atrás
            if (dp[i][c] != dp[i - 1][c]) { r.seleccion[i - 1] = true; c -= ins.pesos[i - 1]; r.peso += ins.pesos[i - 1]; }
        }
        r.valor = dp[n][W]; r.operaciones = ops;
        return r;
    }
}
```

#### `src/Voraz.java`

```java
import java.util.Arrays;

/** Heurística voraz: elige primero los objetos con mayor valor por unidad de peso. */
public class Voraz implements Estrategia {
    public String nombre() { return "Voraz"; }
    @Override public boolean garantizaOptimo() { return false; }

    public Resultado resolver(Instancia ins) {
        Integer[] orden = new Integer[ins.n];
        for (int i = 0; i < ins.n; i++) orden[i] = i;
        Arrays.sort(orden, (a, b) ->
                Long.compare((long) ins.valores[b] * ins.pesos[a], (long) ins.valores[a] * ins.pesos[b]));

        Resultado r = new Resultado(nombre());
        r.seleccion = new boolean[ins.n];
        int restante = ins.capacidad;
        for (int i : orden) {
            r.operaciones++;
            if (ins.pesos[i] <= restante) {
                r.seleccion[i] = true;
                restante -= ins.pesos[i];
                r.peso += ins.pesos[i];
                r.valor += ins.valores[i];
            }
        }
        return r;
    }
}
```

#### `src/Medidor.java`

```java
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Mide tiempo (System.nanoTime) y memoria (bytes asignados por el hilo, vía ThreadMXBean) de cualquier estrategia,
 * valida que la solución sea factible y calcula la calidad frente a la mejor solución conocida.
 * Memoria: se usa "bytes asignados" porque es determinista; medir Runtime.totalMemory-freeMemory es ruidoso por el GC.
 */
public class Medidor {
    private static final com.sun.management.ThreadMXBean MX =
            (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    /** Una ejecución medida. */
    public static Resultado medir(Estrategia e, Instancia ins) {
        long id = Thread.currentThread().threadId();
        long m0 = MX.getThreadAllocatedBytes(id);
        long t0 = System.nanoTime();
        Resultado r = e.resolver(ins);
        r.tiempoNs = System.nanoTime() - t0;
        r.memoriaBytes = MX.getThreadAllocatedBytes(id) - m0;
        r.garantizaOptimo = e.garantizaOptimo();
        verificar(ins, r);
        return r;
    }

    /** Repite 'reps' veces y devuelve la ejecución de mediana (reduce ruido del JIT/GC). */
    public static Resultado medirMediana(Estrategia e, Instancia ins, int reps) {
        List<Resultado> lista = new ArrayList<>();
        for (int i = 0; i < reps; i++) lista.add(medir(e, ins));
        lista.sort((a, b) -> Long.compare(a.tiempoNs, b.tiempoNs));
        return lista.get(reps / 2);
    }

    /** Comprueba que la selección sea consistente con el valor/peso reportado y que respete la capacidad. */
    private static void verificar(Instancia ins, Resultado r) {
        int p = 0, v = 0;
        for (int i = 0; i < ins.n; i++) if (r.seleccion[i]) { p += ins.pesos[i]; v += ins.valores[i]; }
        if (p != r.peso || v != r.valor || p > ins.capacidad)
            throw new IllegalStateException("Solución inválida en " + r.estrategia);
    }

    /** calidad = valor / mejor valor conocido entre los resultados dados (1.0 = óptimo). */
    public static void asignarCalidad(List<Resultado> resultados) {
        int mejor = 0;
        for (Resultado r : resultados) mejor = Math.max(mejor, r.valor);
        for (Resultado r : resultados) r.calidad = mejor == 0 ? 1.0 : (double) r.valor / mejor;
    }
}
```

#### `src/AgenteReglas.java`

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * MÓDULO DE AGENTE BASADO EN REGLAS (sin IA, solo if/else explícitos).
 * Toma las métricas REALES medidas por el sistema (tiempo, memoria, calidad) y recomienda una estrategia.
 *
 * Reglas (en orden):
 *   R0. Entrada inválida o sin métricas -> no se recomienda nada y se explica el motivo.
 *   R1. Descartar estrategias cuyo resultado no está completo (cortadas por tiempo -> sin garantía de óptimo).
 *   R2. Descartar estrategias cuya memoria medida supera la memoria disponible.
 *   R3. Si se requiere solución óptima garantizada: descartar heurísticas sin garantía o con calidad < 1.0
 *       y elegir la candidata exacta de menor tiempo medido.
 *   R4. Si se prioriza velocidad sobre precisión: aceptar estrategias con calidad >= UMBRAL_CALIDAD (0.95)
 *       y elegir la de menor tiempo medido.
 *   R5. Si no queda ninguna candidata: informarlo (no se inventa una recomendación).
 */
public class AgenteReglas {
    public static final double UMBRAL_CALIDAD = 0.95;   // calidad mínima aceptable cuando se prioriza velocidad
    public static final long LIMITE_BT_MS = 5000;        // tope de tiempo para las estrategias exponenciales

    public static class Recomendacion {
        public final boolean valida;
        public final String estrategia;    // null si no hay recomendación
        public final String explicacion;
        Recomendacion(boolean valida, String estrategia, String explicacion) {
            this.valida = valida; this.estrategia = estrategia; this.explicacion = explicacion;
        }
    }

    /** Punto de entrada completo: valida los datos, ejecuta y mide las estrategias, y decide. */
    public static Recomendacion recomendarDesdeDatos(int[] pesos, int[] valores, int capacidad,
                                                     boolean requiereOptimo, long memoriaMaxBytes) {
        Instancia ins;
        try {
            ins = new Instancia(pesos, valores, capacidad);                      // R0
        } catch (IllegalArgumentException ex) {
            return new Recomendacion(false, null, "ENTRADA INVALIDA: " + ex.getMessage());
        }
        if (memoriaMaxBytes <= 0)
            return new Recomendacion(false, null, "ENTRADA INVALIDA: la memoria disponible debe ser > 0.");

        List<Resultado> metricas = new ArrayList<>();
        if (ins.n <= FuerzaBruta.LIMITE_N) metricas.add(Medidor.medir(new FuerzaBruta(), ins));
        metricas.add(Medidor.medir(new BacktrackingPoda(LIMITE_BT_MS), ins));
        metricas.add(Medidor.medir(new ProgramacionDinamica(), ins));
        metricas.add(Medidor.medir(new Voraz(), ins));
        Medidor.asignarCalidad(metricas);
        return decidir(ins, metricas, requiereOptimo, memoriaMaxBytes);
    }

    /** Formatea la calidad evitando que un valor subóptimo (p. ej. 0.999975) se redondee visualmente a 1.0000. */
    private static String formatearCalidad(double calidad) {
        if (calidad < 1.0 && calidad >= 0.99995) {
            return String.format(Locale.US, "%.6f", calidad);
        }
        return String.format(Locale.US, "%.4f", calidad);
    }

    /** Formatea un límite de memoria de forma legible (bytes si es < 1 KB, KB en otro caso). */
    private static String formatearMemoria(long bytes) {
        if (bytes < 1024) return bytes + " bytes";
        return String.format(Locale.US, "%.0f KB", bytes / 1024.0);
    }

    /** Aplica las reglas sobre métricas ya medidas. */
    public static Recomendacion decidir(Instancia ins, List<Resultado> metricas,
                                        boolean requiereOptimo, long memoriaMaxBytes) {
        if (metricas == null || metricas.isEmpty())
            return new Recomendacion(false, null, "ENTRADA INVALIDA: no hay métricas medidas.");

        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US,
                "Entrada: n=%d, capacidad=%d, requiere óptimo=%s, memoria máx=%s.%n",
                ins.n, ins.capacidad, requiereOptimo ? "sí" : "no", formatearMemoria(memoriaMaxBytes)));
        sb.append("Métricas medidas:\n");
        for (Resultado r : metricas)
            sb.append(String.format(Locale.US,
                    "  - %s: %.3f ms, %.1f KB, valor %d, calidad %s%s%s%n",
                    r.estrategia, r.tiempoMs(), r.memoriaKb(), r.valor, formatearCalidad(r.calidad),
                    r.garantizaOptimo ? "" : " (heurística)",
                    r.completo ? "" : " (cortada por tiempo)"));
        if (ins.n > FuerzaBruta.LIMITE_N)
            sb.append("  - Fuerza bruta no se ejecutó: n > " + FuerzaBruta.LIMITE_N + " (crecimiento 2^n).\n");

        Resultado elegida = null;
        for (Resultado r : metricas) {
            if (!r.completo) {                                                   // R1
                sb.append("  * Descartada por tiempo (incompleta): " + r.estrategia + "\n");
                continue;
            }
            if (r.memoriaBytes > memoriaMaxBytes) {                              // R2
                sb.append(String.format(Locale.US, "  * Descartada por memoria: %s (%.1f KB > %s)%n",
                        r.estrategia, r.memoriaKb(), formatearMemoria(memoriaMaxBytes)));
                continue;
            }
            if (requiereOptimo) {                                                // R3
                if (!r.garantizaOptimo || r.calidad < 1.0) {
                    sb.append(String.format(Locale.US,
                            "  * Descartada por optimalidad (R3): %s (calidad %s, garantía óptima=%s)%n",
                            r.estrategia, formatearCalidad(r.calidad), r.garantizaOptimo ? "sí" : "no"));
                    continue;
                }
            } else {                                                             // R4
                if (r.calidad < UMBRAL_CALIDAD) {
                    sb.append(String.format(Locale.US,
                            "  * Descartada por calidad (R4): %s (calidad %s < %.2f)%n",
                            r.estrategia, formatearCalidad(r.calidad), UMBRAL_CALIDAD));
                    continue;
                }
            }
            if (elegida == null || r.tiempoNs < elegida.tiempoNs) elegida = r;
        }

        if (elegida == null) {                                                   // R5
            sb.append("RESULTADO: ninguna estrategia cumple las restricciones con los datos medidos.");
            return new Recomendacion(true, null, sb.toString());
        }
        String criterio = requiereOptimo
                ? "Cumple optimalidad garantizada (calidad " + formatearCalidad(elegida.calidad) + ")"
                : "Prioriza velocidad cumpliendo calidad >= " + String.format(Locale.US, "%.2f", UMBRAL_CALIDAD)
                  + " (calidad " + formatearCalidad(elegida.calidad) + ")";
        sb.append(String.format(Locale.US,
                "RECOMENDACIÓN: %s. %s y es la más rápida entre las candidatas (%.3f ms, %.1f KB).",
                elegida.estrategia, criterio, elegida.tiempoMs(), elegida.memoriaKb()));
        return new Recomendacion(true, elegida.estrategia, sb.toString());
    }
}
```

#### `src/Experimento.java`

```java
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Corre las pruebas con tamaños crecientes y guarda CSV para graficar (tiempo, memoria, calidad). */
public class Experimento {
    static final int[] TAMANOS = {10, 20, 50, 100, 500, 1000};   // aleatorio (6 tamaños crecientes)
    static final int[] TAMANOS_CORR = {10, 20, 25, 30, 40, 50};  // correlacionado (caso difícil para poda)
    static final long SEMILLA = 42;                               // reproducibilidad
    static final int REPS = 15;                                   // mediana de 15 corridas para estrategias rápidas
    static final int REPS_LENTAS = 3;                             // mediana de 3 corridas para estrategias exponenciales lentas
    static final String CABECERA = "n,capacidad,estrategia,tiempo_ms,memoria_kb,operaciones,valor,calidad,completo";

    /** Comparación de estrategias exactas y referencia voraz. */
    public static void correrComparativo(String ruta) throws Exception { correrComparativo(ruta, false); }

    public static void correrComparativo(String ruta, boolean corr) throws Exception {
        calentar();
        try (PrintWriter out = new PrintWriter(ruta)) {
            out.println(CABECERA);
            for (int n : (corr ? TAMANOS_CORR : TAMANOS)) {
                Instancia ins = corr ? Instancia.correlacionada(n, SEMILLA) : Instancia.aleatoria(n, SEMILLA);
                List<Resultado> rs = new ArrayList<>();
                if (n <= FuerzaBruta.LIMITE_N) {
                    int repsFb = n >= 20 ? REPS_LENTAS : REPS;
                    rs.add(Medidor.medirMediana(new FuerzaBruta(), ins, repsFb));
                }
                int repsBt = (corr && n >= 40) ? REPS_LENTAS : REPS;
                rs.add(Medidor.medirMediana(new BacktrackingPoda(AgenteReglas.LIMITE_BT_MS), ins, repsBt));
                rs.add(Medidor.medirMediana(new ProgramacionDinamica(), ins, REPS));
                rs.add(Medidor.medirMediana(new Voraz(), ins, REPS));
                Medidor.asignarCalidad(rs);
                for (Resultado r : rs) { escribir(out, ins, r); System.out.println("n=" + n + "  " + r); }
            }
        }
        System.out.println("-> guardado en " + ruta);
    }

    /** OPTIMIZACIÓN: backtracking sin poda (antes) vs con poda + orden por razón (después). */
    public static void correrOptimizacion(String ruta) throws Exception {
        int[] tamanos = {10, 15, 20, 25, 30};
        calentar();
        try (PrintWriter out = new PrintWriter(ruta)) {
            out.println(CABECERA);
            for (int n : tamanos) {
                Instancia ins = Instancia.aleatoria(n, SEMILLA);
                List<Resultado> rs = new ArrayList<>();
                int repsSimple = n >= 25 ? REPS_LENTAS : REPS;
                Resultado simple = Medidor.medirMediana(new BacktrackingSimple(10000), ins, repsSimple);
                Resultado poda = Medidor.medirMediana(new BacktrackingPoda(10000), ins, REPS);
                if (simple.valor != poda.valor)
                    throw new IllegalStateException("La poda rompió la corrección");
                double speedup = simple.tiempoNs / (double) Math.max(1L, poda.tiempoNs);
                double redTiempo = 100.0 * (1.0 - (double) poda.tiempoNs / Math.max(1L, simple.tiempoNs));
                double redNodos = 100.0 * (1.0 - (double) poda.operaciones / Math.max(1L, simple.operaciones));
                System.out.printf(Locale.US,
                        "✓ Corrección preservada (n=%d) | Speedup=%.1fx | Tiempo: -%.2f%% | Nodos: -%.4f%%%n",
                        n, speedup, redTiempo, redNodos);
                rs.add(simple);
                rs.add(poda);
                rs.add(Medidor.medirMediana(new ProgramacionDinamica(), ins, REPS)); // referencia exacta de calidad
                rs.add(Medidor.medirMediana(new Voraz(), ins, REPS));
                Medidor.asignarCalidad(rs);
                for (Resultado r : rs) { escribir(out, ins, r); System.out.println("n=" + n + "  " + r); }
            }
        }
        System.out.println("-> guardado en " + ruta);
    }

    private static void escribir(PrintWriter out, Instancia ins, Resultado r) {
        out.printf(Locale.US, "%d,%d,%s,%.4f,%.2f,%d,%d,%.4f,%b%n", ins.n, ins.capacidad, r.estrategia,
                r.tiempoMs(), r.memoriaKb(), r.operaciones, r.valor, r.calidad, r.completo);
    }

    /** Calentamiento del JIT para que las primeras mediciones no salgan infladas por compilación en frío. */
    public static void calentar() {
        Instancia pequena = Instancia.aleatoria(16, 1);
        Instancia mediana = Instancia.aleatoria(80, 2);
        for (int i = 0; i < 15; i++) {
            new FuerzaBruta().resolver(pequena);
            new BacktrackingSimple(1000).resolver(pequena);
            new BacktrackingPoda(1000).resolver(pequena);
            new ProgramacionDinamica().resolver(pequena);
            new Voraz().resolver(pequena);
        }
        for (int i = 0; i < 10; i++) {
            new BacktrackingPoda(1000).resolver(mediana);
            new ProgramacionDinamica().resolver(mediana);
            new Voraz().resolver(mediana);
        }
    }
}
```

#### `src/Main.java`

```java
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Locale;

/**
 * Punto de entrada.
 * Uso: java -cp out Main [demo | experimento | correlacionado | optimizacion | agente
 *                        | single <fb|bt|pd|voraz> <n>
 *                        | batch <fb|bt|pd|voraz> <n> <iteraciones>]
 */
public class Main {
    public static void main(String[] args) throws Exception {
        String modo = args.length > 0 ? args[0] : "demo";
        switch (modo) {
            case "demo": demo(); break;
            case "experimento": Experimento.correrComparativo("resultados/experimento.csv"); break;
            case "correlacionado": Experimento.correrComparativo("resultados/correlacionado.csv", true); break;
            case "optimizacion": Experimento.correrOptimizacion("resultados/optimizacion.csv"); break;
            case "agente": escenariosAgente(); break;
            case "single": ejecutarIndividual(args); break;
            case "batch": ejecutarLote(args); break;
            default:
                System.out.println("Modo desconocido. Usa: demo | experimento | correlacionado | optimizacion | "
                        + "agente | single <fb|bt|pd|voraz> <n> | batch <fb|bt|pd|voraz> <n> <iteraciones>");
        }
    }

    private static Estrategia crearEstrategia(String id) {
        switch (id) {
            case "fb": return new FuerzaBruta();
            case "bt": return new BacktrackingPoda(AgenteReglas.LIMITE_BT_MS);
            case "pd": return new ProgramacionDinamica();
            case "voraz": return new Voraz();
            default: throw new IllegalArgumentException("Estrategia desconocida: " + id + " (usa fb, bt, pd o voraz)");
        }
    }

    private static void ejecutarIndividual(String[] args) {
        if (args.length != 3)
            throw new IllegalArgumentException("Uso: java -cp out Main single <fb|bt|pd|voraz> <n>");
        String id = args[1];
        int n = Integer.parseInt(args[2]);
        Instancia ins = Instancia.aleatoria(n, Experimento.SEMILLA);
        Estrategia estrategia = crearEstrategia(id);
        Resultado r = Medidor.medir(estrategia, ins);
        System.out.printf(Locale.US, "%s,%d,%.4f,%.2f,%d%n",
                id, n, r.tiempoMs(), r.memoriaKb(), r.operaciones);
    }

    /**
     * Ejecuta un lote continuo de 'iteraciones' corridas en la misma JVM para amortizar el arranque
     * y obtener lecturas estables de energía/emisiones con CodeCarbon por encima del ruido del SO.
     */
    private static void ejecutarLote(String[] args) {
        if (args.length != 4)
            throw new IllegalArgumentException("Uso: java -cp out Main batch <fb|bt|pd|voraz> <n> <iteraciones>");
        String id = args[1];
        int n = Integer.parseInt(args[2]);
        int iteraciones = Integer.parseInt(args[3]);
        if (iteraciones <= 0)
            throw new IllegalArgumentException("iteraciones debe ser > 0");

        Instancia ins = Instancia.aleatoria(n, Experimento.SEMILLA);
        Estrategia estrategia = crearEstrategia(id);
        // Calentamiento breve previo al lote
        int warmup = id.equals("fb") && n >= 20 ? 1 : 5;
        for (int i = 0; i < warmup; i++) estrategia.resolver(ins);

        long checksum = 0;
        long t0 = System.nanoTime();
        for (int i = 0; i < iteraciones; i++) {
            Resultado r = estrategia.resolver(ins);
            checksum += r.valor;
        }
        long elapsedNs = System.nanoTime() - t0;
        double totalS = elapsedNs / 1e9;
        double promedioMs = (elapsedNs / 1e6) / iteraciones;
        System.out.printf(Locale.US, "%s,%d,%d,%.4f,%.4f,%d%n",
                id, n, iteraciones, totalS, promedioMs, checksum);
    }

    static void demo() {
        Instancia ins = Instancia.aleatoria(15, 42);
        System.out.println("Instancia n=" + ins.n + ", capacidad=" + ins.capacidad);
        java.util.List<Resultado> rs = new java.util.ArrayList<>();
        rs.add(Medidor.medir(new FuerzaBruta(), ins));
        rs.add(Medidor.medir(new BacktrackingPoda(5000), ins));
        rs.add(Medidor.medir(new ProgramacionDinamica(), ins));
        rs.add(Medidor.medir(new Voraz(), ins));
        Medidor.asignarCalidad(rs);
        rs.forEach(System.out::println);
    }

    /** Guarda evidencia reproducible de los escenarios del agente en UTF-8. */
    static void escenariosAgente() throws java.io.IOException {
        Experimento.calentar(); // evita ruido de compilación JIT en el primer escenario
        Files.createDirectories(Paths.get("resultados"));
        java.io.PrintStream salidaOriginal = System.out;
        try (java.io.PrintStream archivo = new java.io.PrintStream(
                "resultados/agente_escenarios.txt", StandardCharsets.UTF_8)) {
            System.setOut(archivo);
            imprimirEscenariosAgente();
        } finally {
            System.setOut(salidaOriginal);
        }
        System.out.println("Evidencia guardada en resultados/agente_escenarios.txt");
    }

    private static void imprimirEscenariosAgente() {
        long MB = 1024L * 1024L;
        Instancia a = Instancia.aleatoria(50, 42);
        Instancia b = Instancia.aleatoria(1000, 42);

        System.out.println("=== ESCENARIO 1: NORMAL (n=50, se requiere óptimo garantizado, 256 MB) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(a.pesos, a.valores, a.capacidad, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 2: PRIORIDAD VELOCIDAD (regla R4, n=1000, requiere óptimo=no, 256 MB) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, false, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 3: LIMITE DE MEMORIA (n=1000, requiere óptimo=sí, memoria disponible 8 MB) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, true, 8 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 4: SIN CANDIDATAS (regla R5, n=1000, memoria disponible 64 bytes) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, true, 64).explicacion);

        System.out.println("\n=== ESCENARIO 5: INVALIDO (peso negativo) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(new int[]{5, -3, 4}, new int[]{10, 20, 30}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 6: INVALIDO (pesos nulos) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(null, new int[]{10}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 7: INVALIDO (longitudes distintas) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(new int[]{5, 3}, new int[]{10}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 8: INVALIDO (memoria disponible <= 0) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(a.pesos, a.valores, a.capacidad, true, 0).explicacion);
    }
}
```

#### `src/Tests.java`

```java
/** Casos con resultado conocido, comparación contra fuerza bruta como oráculo y validación del agente. */
public class Tests {
    private static int fallos;

    public static void main(String[] args) {
        probarCaso("óptimo 7", new Instancia(new int[]{2, 3, 4, 5}, new int[]{3, 4, 5, 6}, 5), 7);
        probarCaso("todos caben", new Instancia(new int[]{1, 1, 1}, new int[]{5, 5, 5}, 10), 15);
        probarCaso("capacidad cero", new Instancia(new int[]{2, 3}, new int[]{4, 5}, 0), 0);
        probarCaso("ninguno cabe", new Instancia(new int[]{10, 10}, new int[]{100, 100}, 5), 0);

        // Contraejemplo clásico donde Voraz es subóptimo (w={10,20,30}, v={60,100,120}, W=50 -> óptimo=220, voraz=160)
        Instancia contraejemplo = new Instancia(new int[]{10, 20, 30}, new int[]{60, 100, 120}, 50);
        probarCaso("contraejemplo voraz", contraejemplo, 220);
        Resultado resVoraz = Medidor.medir(new Voraz(), contraejemplo);
        verificar("contraejemplo voraz: heurística subóptima esperada", resVoraz.valor, 160);
        verificarBool("voraz no garantiza óptimo", !resVoraz.garantizaOptimo);

        Instancia aleatoria = Instancia.aleatoria(18, 42);
        int optimo = Medidor.medir(new FuerzaBruta(), aleatoria).valor;
        verificar("oráculo aleatorio: fuerza bruta", optimo, optimo);
        verificar("oráculo aleatorio: backtracking sin poda", Medidor.medir(new BacktrackingSimple(10000), aleatoria).valor, optimo);
        verificar("oráculo aleatorio: backtracking con poda", Medidor.medir(new BacktrackingPoda(10000), aleatoria).valor, optimo);
        verificar("oráculo aleatorio: programación dinámica", Medidor.medir(new ProgramacionDinamica(), aleatoria).valor, optimo);
        Resultado vorazAl = Medidor.medir(new Voraz(), aleatoria);
        verificarBool("oráculo aleatorio: voraz factible y <= óptimo", vorazAl.peso <= aleatoria.capacidad && vorazAl.valor <= optimo);

        // Pruebas del agente basado en reglas (normal, velocidad R4, límite memoria R2, sin candidatas R5, inválidas R0)
        long MB = 1024L * 1024L;
        Instancia grande = Instancia.aleatoria(1000, 42);
        AgenteReglas.Recomendacion rNormal = AgenteReglas.recomendarDesdeDatos(
                aleatoria.pesos, aleatoria.valores, aleatoria.capacidad, true, 256 * MB);
        verificarBool("agente escenario normal recomienda estrategia exacta",
                rNormal.valida && rNormal.estrategia != null && !"Voraz".equals(rNormal.estrategia));

        AgenteReglas.Recomendacion rVel = AgenteReglas.recomendarDesdeDatos(
                grande.pesos, grande.valores, grande.capacidad, false, 256 * MB);
        verificarBool("agente prioridad velocidad (R4) recomienda Voraz",
                rVel.valida && "Voraz".equals(rVel.estrategia));

        AgenteReglas.Recomendacion rMem = AgenteReglas.recomendarDesdeDatos(
                grande.pesos, grande.valores, grande.capacidad, true, 8 * MB);
        verificarBool("agente límite memoria 8MB (R2+R3) recomienda Backtracking con poda",
                rMem.valida && "Backtracking con poda".equals(rMem.estrategia));

        AgenteReglas.Recomendacion rSin = AgenteReglas.recomendarDesdeDatos(
                grande.pesos, grande.valores, grande.capacidad, true, 64);
        verificarBool("agente sin candidatas (R5) devuelve null", rSin.valida && rSin.estrategia == null);

        AgenteReglas.Recomendacion rInv = AgenteReglas.recomendarDesdeDatos(
                new int[]{-1, 2}, new int[]{5, 10}, 5, true, 256 * MB);
        verificarBool("agente entrada inválida (R0) rechaza datos", !rInv.valida && rInv.estrategia == null);

        if (fallos > 0) throw new AssertionError(fallos + " prueba(s) fallaron.");
        System.out.println("Todas las pruebas pasaron.");
    }

    private static void probarCaso(String nombre, Instancia ins, int optimo) {
        verificar(nombre + " (fuerza bruta)", Medidor.medir(new FuerzaBruta(), ins).valor, optimo);
        verificar(nombre + " (backtracking sin poda)", Medidor.medir(new BacktrackingSimple(10000), ins).valor, optimo);
        verificar(nombre + " (backtracking con poda)", Medidor.medir(new BacktrackingPoda(10000), ins).valor, optimo);
        verificar(nombre + " (programación dinámica)", Medidor.medir(new ProgramacionDinamica(), ins).valor, optimo);
        Resultado v = Medidor.medir(new Voraz(), ins);
        verificarBool(nombre + " (voraz factible y <= óptimo)", v.peso <= ins.capacidad && v.valor <= optimo);
    }

    private static void verificar(String nombre, int obtenido, int esperado) {
        if (obtenido != esperado) {
            fallos++;
            System.out.printf("FALLO: %s; esperado=%d, obtenido=%d%n", nombre, esperado, obtenido);
        } else {
            System.out.println("✓ " + nombre);
        }
    }

    private static void verificarBool(String nombre, boolean condicion) {
        if (!condicion) {
            fallos++;
            System.out.println("FALLO: " + nombre);
        } else {
            System.out.println("✓ " + nombre);
        }
    }
}
```

### B.2 Scripts de sostenibilidad, proxy teórico y gráficas (`scripts/*.py`)

#### `scripts/codecarbon_runner.py`

```python
"""Mide consumo energético y emisiones CO2e por estrategia y tamaño usando CodeCarbon en modo offline.

Cada configuración se ejecuta en un lote continuo dentro de la misma JVM (`Main batch`) para
amortizar el arranque de la máquina virtual y obtener lecturas estables por encima del ruido del SO.
"""
import csv
import os
import subprocess

from codecarbon import OfflineEmissionsTracker

PAIS = "MEX"
DETALLE_CSV = os.path.join("resultados", "codecarbon_detalle.csv")
RESUMEN_CSV = os.path.join("resultados", "codecarbon_por_estrategia.csv")

# (estrategia, n, iteraciones_por_lote) calibradas para que cada lote dure ~0.5 - 3.5 s
COMBINACIONES = [
    ("fb", 10, 10000),
    ("fb", 20, 40),
    ("bt", 10, 20000),
    ("bt", 20, 15000),
    ("bt", 50, 8000),
    ("bt", 100, 6000),
    ("bt", 500, 1500),
    ("bt", 1000, 1000),
    ("pd", 10, 15000),
    ("pd", 20, 8000),
    ("pd", 50, 2000),
    ("pd", 100, 1000),
    ("pd", 500, 200),
    ("pd", 1000, 100),
    ("voraz", 10, 30000),
    ("voraz", 20, 20000),
    ("voraz", 50, 15000),
    ("voraz", 100, 10000),
    ("voraz", 500, 3000),
    ("voraz", 1000, 1500),
]

os.makedirs("resultados", exist_ok=True)
# Limpiar ejecuciones previas para no mezclar resultados de distintos equipos de cómputo
if os.path.exists(DETALLE_CSV):
    os.remove(DETALLE_CSV)

filas = []
for estrategia, n, iteraciones in COMBINACIONES:
    nombre = f"mochila-{estrategia}-n{n}-x{iteraciones}"
    tracker = OfflineEmissionsTracker(
        project_name=nombre,
        country_iso_code=PAIS,
        output_dir="resultados",
        output_file="codecarbon_detalle.csv",
        log_level="error",
    )
    tracker.start()
    try:
        proceso = subprocess.run(
            ["java", "-cp", "out", "Main", "batch", estrategia, str(n), str(iteraciones)],
            check=True,
            capture_output=True,
            text=True,
        )
    finally:
        emisiones_kg = tracker.stop()

    datos = proceso.stdout.strip().splitlines()
    if not datos:
        raise RuntimeError(f"Main batch no produjo métricas para {estrategia}, n={n}")
    columnas = datos[-1].split(",")
    if len(columnas) != 6:
        raise RuntimeError(f"Salida CSV inválida para {estrategia}, n={n}: {datos[-1]}")
    if columnas[0] != estrategia or int(columnas[1]) != n or int(columnas[2]) != iteraciones:
        raise RuntimeError(f"Las métricas no corresponden a {estrategia}, n={n}: {datos[-1]}")

    tiempo_lote_java_s = float(columnas[3])
    tiempo_prom_ms = float(columnas[4])
    med = tracker.final_emissions_data
    energia_kwh = med.energy_consumed
    duracion_s = med.duration

    # Normalización por 1,000 ejecuciones para comparación directa entre estrategias
    factor_1000 = 1000.0 / iteraciones
    energia_kwh_1000 = energia_kwh * factor_1000
    emisiones_gco2e_1000 = (emisiones_kg * 1000.0) * factor_1000

    fila = {
        "estrategia": estrategia,
        "n": n,
        "iteraciones": iteraciones,
        "duracion_lote_s": round(duracion_s, 4),
        "tiempo_java_lote_s": round(tiempo_lote_java_s, 4),
        "tiempo_promedio_ms": round(tiempo_prom_ms, 4),
        "energia_lote_kWh": f"{energia_kwh:.6e}",
        "emisiones_lote_kgCO2e": f"{emisiones_kg:.6e}",
        "energia_1000_ejec_kWh": f"{energia_kwh_1000:.6e}",
        "emisiones_1000_ejec_gCO2e": f"{emisiones_gco2e_1000:.6e}",
        "cpu_model": med.cpu_model,
        "cpu_count": med.cpu_count,
        "ram_total_GB": round(med.ram_total_size, 2),
        "os": med.os,
        "codecarbon_version": med.codecarbon_version,
    }
    filas.append(fila)
    print(
        f"{estrategia:5s} n={n:4d} (x{iteraciones:5d}): "
        f"lote={duracion_s:.3f}s | 1000 ejec={energia_kwh_1000:.3e} kWh, {emisiones_gco2e_1000:.4e} gCO2e"
    )

with open(RESUMEN_CSV, "w", newline="", encoding="utf-8") as archivo:
    escritor = csv.DictWriter(archivo, fieldnames=list(filas[0].keys()))
    escritor.writeheader()
    escritor.writerows(filas)

print(f"\nGuardado en {RESUMEN_CSV} (hardware: {filas[0]['cpu_model']}, {filas[0]['ram_total_GB']} GB RAM)")
```

#### `scripts/proxy_teorico.py`

```python
"""Estimación teórica de consumo (independiente del hardware): operaciones elementales según el orden de complejidad.
Proxy relativo: FB = n*2^n, BT peor caso = 2^n, PD = n*W. Se compara con las operaciones realmente contadas.
Uso: python scripts/proxy_teorico.py"""
import math
import pandas as pd

d = pd.read_csv("resultados/experimento.csv")
def teorico(r):
    n, W, e = r["n"], r["capacidad"], r["estrategia"]
    if e == "Fuerza bruta": return n * 2 ** n
    if e.startswith("Backtracking"): return 2 ** n          # peor caso
    if e == "Programacion dinamica": return n * W
    if e == "Voraz": return n * math.log2(n)
    raise ValueError(f"Estrategia desconocida: {e}")
d["ops_teoricas"] = d.apply(teorico, axis=1)
d["log10_ops_teoricas"] = d["ops_teoricas"].apply(lambda x: math.log10(x))      # legible aunque sea 2^1000
d["ops_medidas"] = d["operaciones"]
d["log10_ratio_vs_PD"] = d.apply(lambda r: math.log10(r["ops_teoricas"]) - math.log10(r["n"] * r["capacidad"]), axis=1)
cols = ["n", "estrategia", "log10_ops_teoricas", "ops_medidas", "log10_ratio_vs_PD"]
print(d[cols].to_string(index=False, float_format=lambda x: f"{x:.2f}"))
d[cols].to_csv("resultados/proxy_teorico.csv", index=False)
print("\nNota: el backtracking usa su peor caso O(2^n); en la práctica poda mucho (ver ops_medidas).")
```

#### `scripts/graficas.py`

```python
"""Genera las gráficas del reporte a partir de los CSV de resultados/. Uso: python scripts/graficas.py"""
import os
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import pandas as pd

os.makedirs("graficas", exist_ok=True)


def lineas(df, col, ylabel, titulo, salida, logy=True):
    plt.figure(figsize=(7.2, 4.4))
    for est, g in df.groupby("estrategia"):
        g = g.sort_values("n")
        plt.plot(g["n"], g[col], marker="o", linewidth=1.8, label=est)
    plt.xscale("log")
    plt.xlabel("Tamaño de entrada n (escala log)")
    if logy:
        plt.yscale("log")
    plt.ylabel(ylabel)
    plt.title(titulo)
    plt.grid(alpha=0.3, which="both")
    plt.legend()
    plt.tight_layout()
    plt.savefig(salida, dpi=150)
    plt.close()


# 1) Comparativo, datos aleatorios
d = pd.read_csv("resultados/experimento.csv")
lineas(d, "tiempo_ms", "Tiempo (ms)", "Tiempo vs n — datos aleatorios", "graficas/tiempo_aleatorio.png")
lineas(d, "memoria_kb", "Memoria asignada (KB)", "Memoria vs n — datos aleatorios", "graficas/memoria_aleatorio.png")

# 2) Comparativo, datos correlacionados (caso difícil para la poda)
c = pd.read_csv("resultados/correlacionado.csv")
lineas(c, "tiempo_ms", "Tiempo (ms)", "Tiempo vs n — datos correlacionados", "graficas/tiempo_correlacionado.png")
lineas(c, "operaciones", "Nodos / celdas / subconjuntos", "Operaciones vs n — correlacionados", "graficas/ops_correlacionado.png")

# 3) Optimización antes/después (backtracking sin poda vs con poda)
o = pd.read_csv("resultados/optimizacion.csv")
o = o[o["estrategia"].str.startswith("Backtracking")]
lineas(o, "tiempo_ms", "Tiempo (ms)", "Optimización: antes (sin poda) vs después (con poda)", "graficas/optimizacion_tiempo.png")
lineas(o, "operaciones", "Nodos visitados", "Optimización: nodos visitados", "graficas/optimizacion_nodos.png")
p = o.pivot(index="n", columns="estrategia", values="tiempo_ms")
p["speedup"] = p["Backtracking (sin poda)"] / p["Backtracking con poda"]
p["mejora_%"] = 100.0 * (1.0 - p["Backtracking con poda"] / p["Backtracking (sin poda)"])
print("Speedup antes/después (tiempo ms):\n", p.round(3).to_string())

# 4) Sostenibilidad: emisiones normalizadas por 1,000 ejecuciones (CodeCarbon)
cc_path = "resultados/codecarbon_por_estrategia.csv"
if os.path.exists(cc_path):
    cc = pd.read_csv(cc_path)
    nombres = {
        "fb": "Fuerza bruta",
        "bt": "Backtracking con poda",
        "pd": "Programacion dinamica",
        "voraz": "Voraz",
    }
    cc["estrategia"] = cc["estrategia"].map(nombres).fillna(cc["estrategia"])
    cc["emisiones_1000_ejec_gCO2e"] = cc["emisiones_1000_ejec_gCO2e"].astype(float)
    lineas(
        cc,
        "emisiones_1000_ejec_gCO2e",
        "Emisiones por 1,000 ejecuciones (g CO2e)",
        "Sostenibilidad: emisiones estimadas vs n (CodeCarbon)",
        "graficas/sostenibilidad_emisiones.png",
    )

print("Gráficas guardadas en graficas/")
```


---

## Anexo C — Capturas de Pantalla de Ejecución

A continuación se presentan capturas de consola reales obtenidas en el equipo de pruebas (`Intel Core i5-11320H`, Windows 11 Pro, OpenJDK 21, Python 3.13) durante las distintas fases de ejecución del sistema.

### C.1 Compilación, pruebas unitarias (37 verificaciones) y ejecución `demo`

![Captura 1 — Compilación, pruebas unitarias y demo](../capturas/01_compilacion_pruebas_demo.png)
*Figura C.1 — Compilación limpia con `javac`, ejecución de las 37 pruebas unitarias en `Tests` y corrida `Main demo` con las 4 estrategias.*

### C.2 Evaluación experimental comparativa (`Main experimento`)

![Captura 2 — Evaluación experimental](../capturas/02_experimento_comparativo.png)
*Figura C.2 — Ejecución del experimento principal en 6 tamaños crecientes (`n = 10, 20, 50, 100, 500, 1000`) y exportación a `resultados/experimento.csv`.*

### C.3 Optimización antes vs. después (`Main optimizacion`)

![Captura 3 — Optimización antes vs después](../capturas/03_optimizacion_antes_despues.png)
*Figura C.3 — Comparación directa de `BacktrackingSimple` (sin poda) contra `BacktrackingPoda` (con ordenamiento $v_i/w_i$ y cota superior), verificando preservación de corrección y un speedup de $461{,}536\times$ en $n = 30$.*

### C.4 Módulo de Agente Basado en Reglas (`Main agente` — 8 escenarios)

![Captura 4 — Agente basado en reglas](../capturas/04_agente_reglas_escenarios.png)
*Figura C.4 — Validación del agente determinista en escenarios normal (R3), prioridad velocidad (R4), límite de memoria 8 MB (R2+R3), sin candidatas (R5) y cuatro casos de entrada inválida (R0).*

### C.5 Sostenibilidad (CodeCarbon por lotes), proxy teórico y generación de gráficas

![Captura 5 — Sostenibilidad, proxy teórico y gráficas](../capturas/05_sostenibilidad_codecarbon_graficas.png)
*Figura C.5 — Ejecución del flujo de sostenibilidad en Python (`codecarbon_runner.py`, `proxy_teorico.py` y `graficas.py`).*
