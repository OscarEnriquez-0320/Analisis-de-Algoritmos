import java.util.Arrays;

/**
 * ESTRATEGIA 1 (Unidad 2) + OPTIMIZACIÓN: Backtracking con poda por cota superior.
 * Mejoras sobre BacktrackingSimple:
 *   1) Ordena los objetos por valor/peso descendente (la primera rama ya es la solución voraz -> buen "mejor" inicial).
 *   2) Poda: si valor_actual + cota(mochila fraccionaria) <= mejor, la rama no puede mejorar -> se descarta.
 * Sigue siendo O(2^n) en el peor caso, pero en la práctica poda la gran mayoría del árbol.
 */
public class BacktrackingPoda implements Estrategia {
    private final long limiteMs;
    private int n, cap; private int[] w, v, idx;
    private boolean[] actual, mejorSel; private int mejor; private long nodos, deadlineNs; private boolean abortado;

    public BacktrackingPoda(long limiteMs) { this.limiteMs = limiteMs; }
    public String nombre() { return "Backtracking con poda"; }

    public Resultado resolver(Instancia ins) {
        n = ins.n; cap = ins.capacidad;
        Integer[] orden = new Integer[n];
        for (int i = 0; i < n; i++) orden[i] = i;
        // ordenar por razón valor/peso descendente (comparación cruzada, sin decimales)
        Arrays.sort(orden, (a, b) -> Long.compare((long) ins.valores[b] * ins.pesos[a], (long) ins.valores[a] * ins.pesos[b]));
        idx = new int[n]; w = new int[n]; v = new int[n];
        for (int k = 0; k < n; k++) { idx[k] = orden[k]; w[k] = ins.pesos[idx[k]]; v[k] = ins.valores[idx[k]]; }

        actual = new boolean[n]; mejorSel = new boolean[n];
        mejor = 0; nodos = 0; abortado = false;
        deadlineNs = System.nanoTime() + limiteMs * 1_000_000L;
        bt(0, 0, 0);

        Resultado r = new Resultado(nombre());
        r.seleccion = new boolean[n];
        for (int k = 0; k < n; k++) if (mejorSel[k]) { r.seleccion[idx[k]] = true; r.peso += w[k]; }
        r.valor = mejor; r.operaciones = nodos; r.completo = !abortado;
        return r;
    }

    /** Cota superior: llena lo que queda de mochila permitiendo fraccionar el último objeto. */
    private long cota(int k, int restante) {
        double suma = 0;
        for (int j = k; j < n; j++) {
            if (w[j] <= restante) { restante -= w[j]; suma += v[j]; }
            else { suma += (double) v[j] * restante / w[j]; break; }
        }
        return (long) Math.floor(suma);   // valores enteros -> el óptimo no puede superar el piso de la cota
    }

    private void bt(int k, int peso, int valor) {
        if (abortado) return;
        nodos++;
        if ((nodos & 4095) == 0 && System.nanoTime() > deadlineNs) { abortado = true; return; }
        if (valor > mejor) { mejor = valor; System.arraycopy(actual, 0, mejorSel, 0, n); }
        if (k == n) return;
        if (valor + cota(k, cap - peso) <= mejor) return;      // PODA
        if (peso + w[k] <= cap) {
            actual[k] = true;
            bt(k + 1, peso + w[k], valor + v[k]);
            actual[k] = false;
        }
        bt(k + 1, peso, valor);
    }
}
