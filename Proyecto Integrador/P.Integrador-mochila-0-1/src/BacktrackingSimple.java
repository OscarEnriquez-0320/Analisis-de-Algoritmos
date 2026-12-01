/**
 * Backtracking SIN poda por cota (VERSIÓN INICIAL, base para la comparación antes/después).
 * Solo descarta ramas que ya exceden la capacidad. Peor caso: O(2^n).
 */
public class BacktrackingSimple implements Estrategia {
    private final long limiteMs;
    private Instancia ins; private Resultado res;
    private boolean[] actual; private int mejor; private long nodos; private long deadlineNs; private boolean abortado;

    public BacktrackingSimple(long limiteMs) { this.limiteMs = limiteMs; }
    public String nombre() { return "Backtracking (sin poda)"; }

    public Resultado resolver(Instancia ins) {
        this.ins = ins; res = new Resultado(nombre());
        actual = new boolean[ins.n]; res.seleccion = new boolean[ins.n];
        mejor = 0; nodos = 0; abortado = false;
        deadlineNs = System.nanoTime() + limiteMs * 1_000_000L;
        bt(0, 0, 0);
        for (int i = 0; i < ins.n; i++) if (res.seleccion[i]) res.peso += ins.pesos[i];
        res.valor = mejor; res.operaciones = nodos; res.completo = !abortado;
        return res;
    }

    private void bt(int i, int peso, int valor) {
        if (abortado) return;
        nodos++;
        if ((nodos & 4095) == 0 && System.nanoTime() > deadlineNs) { abortado = true; return; }
        if (valor > mejor) { mejor = valor; System.arraycopy(actual, 0, res.seleccion, 0, ins.n); }
        if (i == ins.n) return;
        if (peso + ins.pesos[i] <= ins.capacidad) {          // rama "tomar"
            actual[i] = true;
            bt(i + 1, peso + ins.pesos[i], valor + ins.valores[i]);
            actual[i] = false;
        }
        bt(i + 1, peso, valor);                               // rama "no tomar"
    }
}
