import java.util.ArrayList;
import java.util.List;

/**
 * MÓDULO DE AGENTE BASADO EN REGLAS (sin IA, solo if/else explícitos).
 * Toma las métricas REALES medidas por el sistema (tiempo, memoria, calidad) y recomienda una estrategia.
 *
 * Reglas (en orden):
 *   R0. Entrada inválida o sin métricas -> no se recomienda nada y se explica el motivo.
 *   R1. Descartar estrategias cuyo resultado no está completo (cortadas por tiempo -> sin garantía de óptimo).
 *   R2. Descartar estrategias cuya memoria medida supera la memoria disponible.
 *   R3. Si se requiere solución óptima: quedarse con las de calidad = 1.0 y elegir la de menor tiempo medido.
 *   R4. Si se prioriza velocidad: aceptar calidad >= UMBRAL_CALIDAD y elegir la de menor tiempo medido.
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

    /** Aplica las reglas sobre métricas ya medidas. */
    public static Recomendacion decidir(Instancia ins, List<Resultado> metricas,
                                        boolean requiereOptimo, long memoriaMaxBytes) {
        if (metricas == null || metricas.isEmpty())
            return new Recomendacion(false, null, "ENTRADA INVALIDA: no hay métricas medidas.");

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Entrada: n=%d, capacidad=%d, requiere óptimo=%s, memoria máx=%.0f KB.%n",
                ins.n, ins.capacidad, requiereOptimo ? "sí" : "no", memoriaMaxBytes / 1024.0));
        sb.append("Métricas medidas:\n");
        for (Resultado r : metricas)
            sb.append(String.format("  - %s: %.3f ms, %.1f KB, calidad %.4f%s%n", r.estrategia, r.tiempoMs(),
                    r.memoriaKb(), r.calidad, r.completo ? "" : " (cortada por tiempo)"));
        if (ins.n > FuerzaBruta.LIMITE_N)
            sb.append("  - Fuerza bruta no se ejecutó: n > " + FuerzaBruta.LIMITE_N + " (crecimiento 2^n).\n");

        Resultado elegida = null;
        for (Resultado r : metricas) {
            if (!r.completo) continue;                                           // R1
            if (r.memoriaBytes > memoriaMaxBytes) {                              // R2
                sb.append("  * Descartada por memoria: " + r.estrategia + String.format(" (%.1f KB)%n", r.memoriaKb()));
                continue;
            }
            double minCalidad = requiereOptimo ? 1.0 : UMBRAL_CALIDAD;           // R3 / R4
            if (r.calidad < minCalidad) continue;
            if (elegida == null || r.tiempoNs < elegida.tiempoNs) elegida = r;
        }

        if (elegida == null) {                                                   // R5
            sb.append("RESULTADO: ninguna estrategia cumple las restricciones con los datos medidos.");
            return new Recomendacion(true, null, sb.toString());
        }
        sb.append(String.format("RECOMENDACIÓN: %s. Cumple la calidad exigida (%.4f) y es la más rápida entre las "
                + "candidatas (%.3f ms).", elegida.estrategia, elegida.calidad, elegida.tiempoMs()));
        return new Recomendacion(true, elegida.estrategia, sb.toString());
    }
}
