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
