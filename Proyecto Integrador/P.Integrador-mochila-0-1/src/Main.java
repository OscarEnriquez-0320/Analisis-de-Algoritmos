/** Punto de entrada.  Uso: java -cp out Main [demo | experimento | correlacionado | optimizacion | agente | single <fb|bt|pd> <n>] */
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
            default: System.out.println("Modo desconocido. Usa: demo | experimento | correlacionado | optimizacion | agente | single <fb|bt|pd> <n>");
        }
    }

    private static void ejecutarIndividual(String[] args) {
        if (args.length != 3)
            throw new IllegalArgumentException("Uso: java -cp out Main single <fb|bt|pd> <n>");
        String id = args[1];
        int n = Integer.parseInt(args[2]);
        Instancia ins = Instancia.aleatoria(n, Experimento.SEMILLA);
        Estrategia estrategia;
        switch (id) {
            case "fb": estrategia = new FuerzaBruta(); break;
            case "bt": estrategia = new BacktrackingPoda(AgenteReglas.LIMITE_BT_MS); break;
            case "pd": estrategia = new ProgramacionDinamica(); break;
            default: throw new IllegalArgumentException("Estrategia desconocida: " + id + " (usa fb, bt o pd)");
        }
        Resultado r = Medidor.medir(estrategia, ins);
        System.out.printf(java.util.Locale.US, "%s,%d,%.4f,%.2f,%d%n",
                id, n, r.tiempoMs(), r.memoriaKb(), r.operaciones);
    }

    static void demo() {
        Instancia ins = Instancia.aleatoria(15, 42);
        System.out.println("Instancia n=" + ins.n + ", capacidad=" + ins.capacidad);
        java.util.List<Resultado> rs = new java.util.ArrayList<>();
        rs.add(Medidor.medir(new FuerzaBruta(), ins));
        rs.add(Medidor.medir(new BacktrackingPoda(5000), ins));
        rs.add(Medidor.medir(new ProgramacionDinamica(), ins));
        Medidor.asignarCalidad(rs);
        rs.forEach(System.out::println);
    }

    /** Guarda evidencia reproducible de los escenarios del agente en UTF-8. */
    static void escenariosAgente() throws java.io.IOException {
        java.nio.file.Files.createDirectories(java.nio.file.Paths.get("resultados"));
        java.io.PrintStream salidaOriginal = System.out;
        try (java.io.PrintStream archivo = new java.io.PrintStream(
                "resultados/agente_escenarios.txt", java.nio.charset.StandardCharsets.UTF_8)) {
            System.setOut(archivo);
            imprimirEscenariosAgente();
        } finally {
            System.setOut(salidaOriginal);
        }
        System.out.println("Evidencia guardada en resultados/agente_escenarios.txt");
    }

    private static void imprimirEscenariosAgente() {
        long MB = 1024 * 1024;
        System.out.println("=== ESCENARIO 1: NORMAL (n=50, se requiere óptimo, 256 MB) ===");
        Instancia a = Instancia.aleatoria(50, 42);
        System.out.println(AgenteReglas.recomendarDesdeDatos(a.pesos, a.valores, a.capacidad, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 2: LIMITE (n=1000, memoria disponible solo 8 MB) ===");
        Instancia b = Instancia.aleatoria(1000, 42);
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, true, 8 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 3: SIN CANDIDATAS (regla R5, memoria 64 bytes) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(b.pesos, b.valores, b.capacidad, true, 64).explicacion);

        System.out.println("\n=== ESCENARIO 4: INVALIDO (peso negativo) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(new int[]{5, -3, 4}, new int[]{10, 20, 30}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 5: INVALIDO (pesos nulos) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(null, new int[]{10}, 8, true, 256 * MB).explicacion);

        System.out.println("\n=== ESCENARIO 6: INVALIDO (longitudes distintas) ===");
        System.out.println(AgenteReglas.recomendarDesdeDatos(new int[]{5, 3}, new int[]{10}, 8, true, 256 * MB).explicacion);
    }
}
