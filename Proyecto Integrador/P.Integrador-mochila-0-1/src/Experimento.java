import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/** Corre las pruebas con tamaños crecientes y guarda CSV para graficar (tiempo, memoria, calidad). */
public class Experimento {
    static final int[] TAMANOS = {10, 20, 50, 100, 500, 1000};   // aleatorio
    static final int[] TAMANOS_CORR = {10, 20, 25, 30, 40, 50};
    static final long SEMILLA = 42;                               // reproducibilidad
    static final int REPS = 3;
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
                if (n <= FuerzaBruta.LIMITE_N) rs.add(Medidor.medirMediana(new FuerzaBruta(), ins, REPS));
                rs.add(Medidor.medirMediana(new BacktrackingPoda(AgenteReglas.LIMITE_BT_MS), ins, REPS));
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
                Resultado simple = Medidor.medirMediana(new BacktrackingSimple(10000), ins, REPS);
                Resultado poda = Medidor.medirMediana(new BacktrackingPoda(10000), ins, REPS);
                if (simple.valor != poda.valor)
                    throw new IllegalStateException("La poda rompió la corrección");
                System.out.println("✓ Corrección preservada (n=" + n + ")");
                rs.add(simple);
                rs.add(poda);
                rs.add(Medidor.medir(new ProgramacionDinamica(), ins));   // referencia exacta de calidad
                rs.add(Medidor.medir(new Voraz(), ins));
                Medidor.asignarCalidad(rs);
                for (Resultado r : rs) { escribir(out, ins, r); System.out.println("n=" + n + "  " + r); }
            }
        }
        System.out.println("-> guardado en " + ruta);
    }

    private static void escribir(PrintWriter out, Instancia ins, Resultado r) {
        out.printf(java.util.Locale.US, "%d,%d,%s,%.4f,%.2f,%d,%d,%.4f,%b%n", ins.n, ins.capacidad, r.estrategia,
                r.tiempoMs(), r.memoriaKb(), r.operaciones, r.valor, r.calidad, r.completo);
    }

    /** Calentamiento del JIT para que las primeras mediciones no salgan infladas. */
    private static void calentar() {
        Instancia w = Instancia.aleatoria(18, 1);
        for (int i = 0; i < 5; i++) {
            new FuerzaBruta().resolver(w); new BacktrackingPoda(1000).resolver(w); new ProgramacionDinamica().resolver(w);
            new Voraz().resolver(w);
        }
    }
}
