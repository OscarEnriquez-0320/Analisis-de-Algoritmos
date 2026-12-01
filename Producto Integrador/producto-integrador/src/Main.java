import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Locale;

/**
 * Punto de entrada.
 * Uso: java -cp out Main [demo | experimento | correlacionado | optimizacion | agente
 *                        | single <fb|bt|pd|voraz> <n>
 *                        | batch <fb|bt|pd|voraz> <n> <iteraciones>]
 */
public class Main {
    public static void main(String[] args) throws Exception {
        String modo = args.length > 0 ? args[0] : "demo";
        switch (modo) {
            case "demo": demo(); break;
            case "experimento": Experimento.correrComparativo("resultados/experimento.csv"); break;
            case "correlacionado": Experimento.correrComparativo("resultados/correlacionado.csv", true); break;
            case "optimizacion": Experimento.correrOptimizacion("resultados/optimizacion.csv"); break;
            case "agente": escenariosAgente(); break;
            case "single": ejecutarIndividual(args); break;
            case "batch": ejecutarLote(args); break;
            default:
                System.out.println("Modo desconocido. Usa: demo | experimento | correlacionado | optimizacion | "
                        + "agente | single <fb|bt|pd|voraz> <n> | batch <fb|bt|pd|voraz> <n> <iteraciones>");
        }
    }

    private static Estrategia crearEstrategia(String id) {
        switch (id) {
            case "fb": return new FuerzaBruta();
            case "bt": return new BacktrackingPoda(AgenteReglas.LIMITE_BT_MS);
            case "pd": return new ProgramacionDinamica();
            case "voraz": return new Voraz();
            default: throw new IllegalArgumentException("Estrategia desconocida: " + id + " (usa fb, bt, pd o voraz)");
        }
    }

    private static void ejecutarIndividual(String[] args) {
        if (args.length != 3)
            throw new IllegalArgumentException("Uso: java -cp out Main single <fb|bt|pd|voraz> <n>");
        String id = args[1];
        int n = Integer.parseInt(args[2]);
        Instancia ins = Instancia.aleatoria(n, Experimento.SEMILLA);
        Estrategia estrategia = crearEstrategia(id);
        Resultado r = Medidor.medir(estrategia, ins);
        System.out.printf(Locale.US, "%s,%d,%.4f,%.2f,%d%n",
                id, n, r.tiempoMs(), r.memoriaKb(), r.operaciones);
    }

    /**
     * Ejecuta un lote continuo de 'iteraciones' corridas en la misma JVM para amortizar el arranque
     * y obtener lecturas estables de energía/emisiones con CodeCarbon por encima del ruido del SO.
     */
    private static void ejecutarLote(String[] args) {
        if (args.length != 4)
            throw new IllegalArgumentException("Uso: java -cp out Main batch <fb|bt|pd|voraz> <n> <iteraciones>");
        String id = args[1];
        int n = Integer.parseInt(args[2]);
        int iteraciones = Integer.parseInt(args[3]);
        if (iteraciones <= 0)
            throw new IllegalArgumentException("iteraciones debe ser > 0");

        Instancia ins = Instancia.aleatoria(n, Experimento.SEMILLA);
        Estrategia estrategia = crearEstrategia(id);
        // Calentamiento breve previo al lote
        int warmup = id.equals("fb") && n >= 20 ? 1 : 5;
        for (int i = 0; i < warmup; i++) estrategia.resolver(ins);

        long checksum = 0;
        long t0 = System.nanoTime();
        for (int i = 0; i < iteraciones; i++) {
            Resultado r = estrategia.resolver(ins);
            checksum += r.valor;
        }
        long elapsedNs = System.nanoTime() - t0;
        double totalS = elapsedNs / 1e9;
        double promedioMs = (elapsedNs / 1e6) / iteraciones;
        System.out.printf(Locale.US, "%s,%d,%d,%.4f,%.4f,%d%n",
                id, n, iteraciones, totalS, promedioMs, checksum);
    }

    static void demo() {
        Instancia ins = Instancia.aleatoria(15, 42);
        System.out.println("Instancia n=" + ins.n + ", capacidad=" + ins.capacidad);
        java.util.List<Resultado> rs = new java.util.ArrayList<>();
        rs.add(Medidor.medir(new FuerzaBruta(), ins));
        rs.add(Medidor.medir(new BacktrackingPoda(5000), ins));
        rs.add(Medidor.medir(new ProgramacionDinamica(), ins));
        rs.add(Medidor.medir(new Voraz(), ins));
        Medidor.asignarCalidad(rs);
        rs.forEach(System.out::println);
    }

    /** Guarda evidencia reproducible de los escenarios del agente en UTF-8. */
    static void escenariosAgente() throws java.io.IOException {
        Experimento.calentar(); // evita ruido de compilación JIT en el primer escenario
        Files.createDirectories(Paths.get("resultados"));
        java.io.PrintStream salidaOriginal = System.out;
        try (java.io.PrintStream archivo = new java.io.PrintStream(
                "resultados/agente_escenarios.txt", StandardCharsets.UTF_8)) {
            System.setOut(archivo);
            imprimirEscenariosAgente();
        } finally {
            System.setOut(salidaOriginal);
        }
        System.out.println("Evidencia guardada en resultados/agente_escenarios.txt");
    }

    private static void imprimirEscenariosAgente() {
        long MB = 1024L * 1024L;
        Instancia a = Instancia.aleatoria(50, 42);
        Instancia b = Instancia.aleatoria(1000, 42);

        System.out.println("=== ESCENARIO 1: NORMAL (n=50, se requiere óptimo garantizado, 256 MB) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(a.pesos, a.valores, a.capacidad, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 2: PRIORIDAD VELOCIDAD (regla R4, n=1000, requiere óptimo=no, 256 MB) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, false, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 3: LIMITE DE MEMORIA (n=1000, requiere óptimo=sí, memoria disponible 8 MB) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, true, 8 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 4: SIN CANDIDATAS (regla R5, n=1000, memoria disponible 64 bytes) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, true, 64).explicacion);

        System.out.println("\n=== ESCENARIO 5: INVALIDO (peso negativo) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(new int[]{5, -3, 4}, new int[]{10, 20, 30}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 6: INVALIDO (pesos nulos) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(null, new int[]{10}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 7: INVALIDO (longitudes distintas) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(new int[]{5, 3}, new int[]{10}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 8: INVALIDO (memoria disponible <= 0) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(a.pesos, a.valores, a.capacidad, true, 0).explicacion);
    }
}
