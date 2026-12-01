/** Resultado de ejecutar una estrategia: solución + métricas medidas. */
public class Resultado {
    public final String estrategia;
    public int valor;                 // valor total de los objetos elegidos
    public int peso;                  // peso total de los objetos elegidos
    public boolean[] seleccion;       // seleccion[i] = true si el objeto i va en la mochila
    public long tiempoNs;             // tiempo de ejecución
    public long memoriaBytes;         // bytes asignados por el hilo durante la ejecución
    public long operaciones;          // unidad natural: subconjuntos (FB), nodos (BT), celdas de tabla (DP)
    public boolean completo = true;   // false si se cortó por límite de tiempo (no se garantiza óptimo)
    public boolean garantizaOptimo = true; // false para heurísticas como Voraz
    public double calidad = Double.NaN; // valor / mejor valor conocido (1.0 = óptimo)

    public Resultado(String estrategia) { this.estrategia = estrategia; }

    public double tiempoMs()  { return tiempoNs / 1e6; }
    public double memoriaKb() { return memoriaBytes / 1024.0; }

    @Override public String toString() {
        return String.format(java.util.Locale.US,
                "%-28s valor=%-6d peso=%-6d t=%10.3f ms  mem=%10.1f KB  ops=%-12d calidad=%.4f%s",
                estrategia, valor, peso, tiempoMs(), memoriaKb(), operaciones, calidad,
                completo ? "" : "  [CORTADO POR TIEMPO]");
    }
}
