import java.util.Random;

/** Instancia del problema de la mochila 0/1: n objetos, cada uno con peso y valor, y una capacidad W. */
public class Instancia {
    public final int n;
    public final int capacidad;
    public final int[] pesos;
    public final int[] valores;

    /** Valida la entrada (los casos inválidos lanzan IllegalArgumentException con un mensaje claro). */
    public Instancia(int[] pesos, int[] valores, int capacidad) {
        if (pesos == null || valores == null)
            throw new IllegalArgumentException("Los arreglos de pesos y valores no pueden ser nulos.");
        if (pesos.length == 0)
            throw new IllegalArgumentException("Se requiere al menos un objeto (n >= 1).");
        if (pesos.length != valores.length)
            throw new IllegalArgumentException("pesos y valores deben tener la misma longitud.");
        if (capacidad < 0)
            throw new IllegalArgumentException("La capacidad no puede ser negativa.");
        for (int i = 0; i < pesos.length; i++) {
            if (pesos[i] <= 0) throw new IllegalArgumentException("El peso del objeto " + i + " debe ser > 0.");
            if (valores[i] < 0) throw new IllegalArgumentException("El valor del objeto " + i + " no puede ser negativo.");
        }
        this.n = pesos.length;
        this.capacidad = capacidad;
        this.pesos = pesos.clone();
        this.valores = valores.clone();
    }

    /** Genera una instancia reproducible (misma semilla = mismos datos). Capacidad = 50% del peso total. */
    public static Instancia aleatoria(int n, long semilla) {
        Random r = new Random(semilla);
        int[] p = new int[n], v = new int[n];
        int suma = 0;
        for (int i = 0; i < n; i++) {
            p[i] = 1 + r.nextInt(30);
            v[i] = 1 + r.nextInt(100);
            suma += p[i];
        }
        return new Instancia(p, v, Math.max(1, suma / 2));
    }

    /** Instancia "fuertemente correlacionada" (valor = 3*peso + 10): el caso difícil para la poda por cota. */
    public static Instancia correlacionada(int n, long semilla) {
        Random r = new Random(semilla);
        int[] p = new int[n], v = new int[n];
        int suma = 0;
        for (int i = 0; i < n; i++) { p[i] = 1 + r.nextInt(30); v[i] = 3 * p[i] + 10; suma += p[i]; }
        return new Instancia(p, v, Math.max(1, suma / 2));
    }
}
