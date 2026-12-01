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
