# Modelado — Mochila 0/1 (Opción B)

**Problema:** dado un conjunto de n paquetes con peso y valor, y un vehículo/mochila con capacidad W, elegir qué paquetes cargar
para maximizar el valor total sin exceder la capacidad. Cada paquete se toma completo o no se toma (0/1).

## Entradas
| Símbolo | Descripción | Dominio |
|---|---|---|
| n | número de objetos | entero >= 1 |
| w[i] | peso del objeto i | entero > 0 |
| v[i] | valor del objeto i | entero >= 0 |
| W | capacidad | entero >= 0 |

## Salida
Vector x ∈ {0,1}^n (`boolean[] seleccion`), con el valor total y el peso total de la selección.

## Restricciones
- Capacidad: Σ w[i]·x[i] ≤ W
- Binariedad: x[i] ∈ {0,1}
- Validación de entrada (arreglos no nulos, misma longitud, pesos > 0, valores ≥ 0, W ≥ 0) en `Instancia`.

## Función objetivo
Maximizar Σ v[i]·x[i]

## Estructuras de datos
| Estructura | Uso | Por qué |
|---|---|---|
| `int[] pesos`, `int[] valores` | representación de la instancia | acceso O(1), mínima memoria |
| `long` como máscara de bits | subconjuntos en fuerza bruta | evita crear 2^n objetos |
| `int[][] dp` de (n+1)×(W+1) | tabla de la PD | permite reconstruir la solución |
| `boolean[] actual / mejor` | estado del backtracking | backtrack O(1) por paso |
| `int[] idx` (orden por razón v/w) | backtracking con poda | cota rápida |

## Complejidad (para el reporte)
| Estrategia | Mejor caso | Caso promedio | Peor caso | Espacio auxiliar | Espacio total | Óptimo |
|---|---|---|---|---|---|---|
| Fuerza bruta | O(n·2ⁿ) | O(n·2ⁿ) | O(n·2ⁿ) | O(1) | O(n) | sí |
| Backtracking sin poda | O(2ⁿ) | O(2ⁿ) | O(2ⁿ) | O(n) | O(n) | sí |
| Backtracking con poda | O(n log n) si la primera rama es óptima | ≈ O(n·W), estimación empírica | O(2ⁿ) | O(n) | O(n) | sí |
| Programación dinámica | O(n·W) | O(n·W) | O(n·W) | O(n·W) | O(n·W) + O(n) | sí |
| Voraz | O(n log n) | O(n log n) | O(n log n) | O(n) | O(n) | no garantizado |

La programación dinámica conserva la tabla completa `dp[i][c]` para reconstruir qué objetos forman la solución. Si solo se necesitara calcular el valor óptimo, bastaría guardar dos filas y el espacio auxiliar se reduciría a O(W).

La estrategia voraz ordena por valor/peso en O(n log n) y recorre los objetos en O(n), para O(n log n) total y O(n) espacio. Es una heurística: para mochila 0/1 no garantiza el óptimo.

La fila de backtracking con poda presenta el modelo de complejidad solicitado para el reporte. En esta implementación, sin embargo, `cota` recorre los objetos restantes en cada nodo; por ello, el costo de calcular cotas puede llegar a O(n) por nodo y, incluso siguiendo una sola rama, el mejor caso puede ser O(n²), no estrictamente O(n log n).

Unidad de "operación" usada en las mediciones: subconjuntos evaluados (FB), nodos visitados (BT), celdas de la tabla (PD).
