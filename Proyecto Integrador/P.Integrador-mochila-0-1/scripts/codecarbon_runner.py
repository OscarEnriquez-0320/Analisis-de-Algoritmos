"""Mide consumo por estrategia y tamaño usando CodeCarbon en modo offline."""
import csv
import os
import subprocess

from codecarbon import OfflineEmissionsTracker

PAIS = "MEX"
COMBINACIONES = [
    ("fb", n) for n in (10, 20)
] + [
    (estrategia, n)
    for estrategia in ("bt", "pd")
    for n in (10, 20, 50, 100, 500, 1000)
]
filas = []
os.makedirs("resultados", exist_ok=True)

for estrategia, n in COMBINACIONES:
    nombre = f"mochila-{estrategia}-n{n}"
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
            ["java", "-cp", "out", "Main", "single", estrategia, str(n)],
            check=True,
            capture_output=True,
            text=True,
        )
    finally:
        emisiones = tracker.stop()

    datos = proceso.stdout.strip().splitlines()
    if not datos:
        raise RuntimeError(f"Main single no produjo métricas para {estrategia}, n={n}")
    columnas = datos[-1].split(",")
    if len(columnas) != 5:
        raise RuntimeError(f"Salida CSV inválida para {estrategia}, n={n}: {datos[-1]}")
    if columnas[0] != estrategia or int(columnas[1]) != n:
        raise RuntimeError(f"Las métricas no corresponden a {estrategia}, n={n}: {datos[-1]}")

    mediciones = tracker.final_emissions_data
    fila = {
        "estrategia": estrategia,
        "n": n,
        "emisiones_kgCO2e": emisiones,
        "energia_kWh": mediciones.energy_consumed,
        "duracion_s": mediciones.duration,
    }
    filas.append(fila)
    print(f"{estrategia}, n={n}: {emisiones:.3e} kgCO2e, "
          f"{mediciones.energy_consumed:.3e} kWh, {mediciones.duration:.3f} s")

with open("resultados/codecarbon_por_estrategia.csv", "w", newline="", encoding="utf-8") as archivo:
    columnas = ["estrategia", "n", "emisiones_kgCO2e", "energia_kWh", "duracion_s"]
    escritor = csv.DictWriter(archivo, fieldnames=columnas)
    escritor.writeheader()
    escritor.writerows(filas)
print("\nGuardado en resultados/codecarbon_por_estrategia.csv")
