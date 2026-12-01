/**
 * ALGORITMO BASE. Evalúa los 2^n subconjuntos usando una máscara de bits.
 * Tiempo: O(n * 2^n). Espacio: O(n). Solo es viable para n pequeño.
 */
public class FuerzaBruta implements Estrategia {
    public static final int LIMITE_N = 25;   // 2^25 ya es ~33 millones de subconjuntos

    public String nombre() { return "Fuerza bruta"; }

    public Resultado resolver(Instancia ins) {
        if (ins.n > LIMITE_N)
            throw new IllegalArgumentException("Fuerza bruta no es viable para n > " + LIMITE_N);
        Resultado r = new Resultado(nombre());
        long mejorMask = 0; int mejorV = 0; long ops = 0;
        long total = 1L << ins.n;
        for (long mask = 0; mask < total; mask++) {
            int p = 0, v = 0;
            for (int i = 0; i < ins.n; i++)
                if (((mask >> i) & 1L) == 1L) { p += ins.pesos[i]; v += ins.valores[i]; }
            ops++;
            if (p <= ins.capacidad && v > mejorV) { mejorV = v; mejorMask = mask; }
        }
        r.seleccion = new boolean[ins.n];
        for (int i = 0; i < ins.n; i++) {
            r.seleccion[i] = ((mejorMask >> i) & 1L) == 1L;
            if (r.seleccion[i]) r.peso += ins.pesos[i];
        }
        r.valor = mejorV;
        r.operaciones = ops;
        return r;
    }
}
