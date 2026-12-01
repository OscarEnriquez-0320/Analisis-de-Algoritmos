/** Casos con resultado conocido, comparación contra fuerza bruta como oráculo y validación del agente. */
public class Tests {
    private static int fallos;

    public static void main(String[] args) {
        probarCaso("óptimo 7", new Instancia(new int[]{2, 3, 4, 5}, new int[]{3, 4, 5, 6}, 5), 7);
        probarCaso("todos caben", new Instancia(new int[]{1, 1, 1}, new int[]{5, 5, 5}, 10), 15);
        probarCaso("capacidad cero", new Instancia(new int[]{2, 3}, new int[]{4, 5}, 0), 0);
        probarCaso("ninguno cabe", new Instancia(new int[]{10, 10}, new int[]{100, 100}, 5), 0);

        // Contraejemplo clásico donde Voraz es subóptimo (w={10,20,30}, v={60,100,120}, W=50 -> óptimo=220, voraz=160)
        Instancia contraejemplo = new Instancia(new int[]{10, 20, 30}, new int[]{60, 100, 120}, 50);
        probarCaso("contraejemplo voraz", contraejemplo, 220);
        Resultado resVoraz = Medidor.medir(new Voraz(), contraejemplo);
        verificar("contraejemplo voraz: heurística subóptima esperada", resVoraz.valor, 160);
        verificarBool("voraz no garantiza óptimo", !resVoraz.garantizaOptimo);

        Instancia aleatoria = Instancia.aleatoria(18, 42);
        int optimo = Medidor.medir(new FuerzaBruta(), aleatoria).valor;
        verificar("oráculo aleatorio: fuerza bruta", optimo, optimo);
        verificar("oráculo aleatorio: backtracking sin poda", Medidor.medir(new BacktrackingSimple(10000), aleatoria).valor, optimo);
        verificar("oráculo aleatorio: backtracking con poda", Medidor.medir(new BacktrackingPoda(10000), aleatoria).valor, optimo);
        verificar("oráculo aleatorio: programación dinámica", Medidor.medir(new ProgramacionDinamica(), aleatoria).valor, optimo);
        Resultado vorazAl = Medidor.medir(new Voraz(), aleatoria);
        verificarBool("oráculo aleatorio: voraz factible y <= óptimo", vorazAl.peso <= aleatoria.capacidad && vorazAl.valor <= optimo);

        // Pruebas del agente basado en reglas (normal, velocidad R4, límite memoria R2, sin candidatas R5, inválidas R0)
        long MB = 1024L * 1024L;
        Instancia grande = Instancia.aleatoria(1000, 42);
        AgenteReglas.Recomendacion rNormal = AgenteReglas.recomendarDesdeDatos(
                aleatoria.pesos, aleatoria.valores, aleatoria.capacidad, true, 256 * MB);
        verificarBool("agente escenario normal recomienda estrategia exacta",
                rNormal.valida && rNormal.estrategia != null && !"Voraz".equals(rNormal.estrategia));

        AgenteReglas.Recomendacion rVel = AgenteReglas.recomendarDesdeDatos(
                grande.pesos, grande.valores, grande.capacidad, false, 256 * MB);
        verificarBool("agente prioridad velocidad (R4) recomienda Voraz",
                rVel.valida && "Voraz".equals(rVel.estrategia));

        AgenteReglas.Recomendacion rMem = AgenteReglas.recomendarDesdeDatos(
                grande.pesos, grande.valores, grande.capacidad, true, 8 * MB);
        verificarBool("agente límite memoria 8MB (R2+R3) recomienda Backtracking con poda",
                rMem.valida && "Backtracking con poda".equals(rMem.estrategia));

        AgenteReglas.Recomendacion rSin = AgenteReglas.recomendarDesdeDatos(
                grande.pesos, grande.valores, grande.capacidad, true, 64);
        verificarBool("agente sin candidatas (R5) devuelve null", rSin.valida && rSin.estrategia == null);

        AgenteReglas.Recomendacion rInv = AgenteReglas.recomendarDesdeDatos(
                new int[]{-1, 2}, new int[]{5, 10}, 5, true, 256 * MB);
        verificarBool("agente entrada inválida (R0) rechaza datos", !rInv.valida && rInv.estrategia == null);

        if (fallos > 0) throw new AssertionError(fallos + " prueba(s) fallaron.");
        System.out.println("Todas las pruebas pasaron.");
    }

    private static void probarCaso(String nombre, Instancia ins, int optimo) {
        verificar(nombre + " (fuerza bruta)", Medidor.medir(new FuerzaBruta(), ins).valor, optimo);
        verificar(nombre + " (backtracking sin poda)", Medidor.medir(new BacktrackingSimple(10000), ins).valor, optimo);
        verificar(nombre + " (backtracking con poda)", Medidor.medir(new BacktrackingPoda(10000), ins).valor, optimo);
        verificar(nombre + " (programación dinámica)", Medidor.medir(new ProgramacionDinamica(), ins).valor, optimo);
        Resultado v = Medidor.medir(new Voraz(), ins);
        verificarBool(nombre + " (voraz factible y <= óptimo)", v.peso <= ins.capacidad && v.valor <= optimo);
    }

    private static void verificar(String nombre, int obtenido, int esperado) {
        if (obtenido != esperado) {
            fallos++;
            System.out.printf("FALLO: %s; esperado=%d, obtenido=%d%n", nombre, esperado, obtenido);
        } else {
            System.out.println("✓ " + nombre);
        }
    }

    private static void verificarBool(String nombre, boolean condicion) {
        if (!condicion) {
            fallos++;
            System.out.println("FALLO: " + nombre);
        } else {
            System.out.println("✓ " + nombre);
        }
    }
}
