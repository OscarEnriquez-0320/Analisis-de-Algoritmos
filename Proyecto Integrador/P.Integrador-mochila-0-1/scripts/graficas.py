"""Genera las gráficas del reporte a partir de los CSV de resultados/. Uso: python scripts/graficas.py"""
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import pandas as pd

def lineas(df, col, ylabel, titulo, salida, logy=True):
    plt.figure(figsize=(7, 4.2))
    for est, g in df.groupby("estrategia"):
        plt.plot(g["n"], g[col], marker="o", label=est)
    plt.xscale("log"); plt.xlabel("Tamaño de entrada n (escala log)")
    if logy: plt.yscale("log")
    plt.ylabel(ylabel); plt.title(titulo); plt.grid(alpha=.3, which="both"); plt.legend()
    plt.tight_layout(); plt.savefig(salida, dpi=150); plt.close()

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
print("Speedup antes/después:\n", p.round(3).to_string())
print("Gráficas guardadas en graficas/")
