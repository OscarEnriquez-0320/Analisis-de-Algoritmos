/**
 * ESTRATEGIA 2 (Unidad 3): Programación dinámica para la mochila 0/1.
 * dp[i][c] = mejor valor usando los primeros i objetos con capacidad c.
 *   dp[i][c] = max( dp[i-1][c],  dp[i-1][c - w_i] + v_i )   (si c >= w_i)
 * Tiempo: O(n*W). Espacio: O(n*W) (se guarda la tabla completa para reconstruir la solución).
 * Es pseudo-polinomial: depende del valor numérico de W, no solo de n.
 */
public class ProgramacionDinamica implements Estrategia {
    public String nombre() { return "Programacion dinamica"; }

    public Resultado resolver(Instancia ins) {
        int n = ins.n, W = ins.capacidad;
        int[][] dp = new int[n + 1][W + 1];
        long ops = 0;
        for (int i = 1; i <= n; i++) {
            int wi = ins.pesos[i - 1], vi = ins.valores[i - 1];
            for (int c = 0; c <= W; c++) {
                dp[i][c] = dp[i - 1][c];
                if (c >= wi && dp[i - 1][c - wi] + vi > dp[i][c]) dp[i][c] = dp[i - 1][c - wi] + vi;
                ops++;
            }
        }
        Resultado r = new Resultado(nombre());
        r.seleccion = new boolean[n];
        int c = W;
        for (int i = n; i >= 1; i--) {                 // reconstrucción hacia atrás
            if (dp[i][c] != dp[i - 1][c]) { r.seleccion[i - 1] = true; c -= ins.pesos[i - 1]; r.peso += ins.pesos[i - 1]; }
        }
        r.valor = dp[n][W]; r.operaciones = ops;
        return r;
    }
}
