/** Casos con resultado conocido y comparación contra fuerza bruta como oráculo. */
public class Tests {
    private static int fallos;

    public static void main(String[] args) {
        probarCaso("óptimo 7", new Instancia(new int[]{2, 3, 4, 5}, new int[]{3, 4, 5, 6}, 5), 7);
        probarCaso("todos caben", new Instancia(new int[]{1, 1, 1}, new int[]{5, 5, 5}, 10), 15);
        probarCaso("capacidad cero", new Instancia(new int[]{2, 3}, new int[]{4, 5}, 0), 0);
        probarCaso("ninguno cabe", new Instancia(new int[]{10, 10}, new int[]{100, 100}, 5), 0);

        Instancia aleatoria = Instancia.aleatoria(18, 42);
        int optimo = Medidor.medir(new FuerzaBruta(), aleatoria).valor;
        verificar("oráculo aleatorio: fuerza bruta", optimo, optimo);
        verificar("oráculo aleatorio: backtracking", Medidor.medir(new BacktrackingPoda(10000), aleatoria).valor, optimo);
        verificar("oráculo aleatorio: programación dinámica", Medidor.medir(new ProgramacionDinamica(), aleatoria).valor, optimo);

        if (fallos > 0) throw new AssertionError(fallos + " prueba(s) fallaron.");
        System.out.println("Todas las pruebas pasaron.");
    }

    private static void probarCaso(String nombre, Instancia ins, int optimo) {
        verificar(nombre + " (fuerza bruta)", Medidor.medir(new FuerzaBruta(), ins).valor, optimo);
        verificar(nombre + " (backtracking)", Medidor.medir(new BacktrackingPoda(10000), ins).valor, optimo);
        verificar(nombre + " (programación dinámica)", Medidor.medir(new ProgramacionDinamica(), ins).valor, optimo);
    }

    private static void verificar(String nombre, int obtenido, int esperado) {
        if (obtenido != esperado) {
            fallos++;
            System.out.printf("FALLO: %s; esperado=%d, obtenido=%d%n", nombre, esperado, obtenido);
        } else {
            System.out.println("✓ " + nombre);
        }
    }
}
