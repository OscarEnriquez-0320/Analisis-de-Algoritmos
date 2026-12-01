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
