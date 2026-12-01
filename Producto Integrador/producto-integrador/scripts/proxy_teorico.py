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
