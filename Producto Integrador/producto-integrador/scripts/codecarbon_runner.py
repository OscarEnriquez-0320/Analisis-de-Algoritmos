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
