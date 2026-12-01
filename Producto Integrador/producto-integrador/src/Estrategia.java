/** Contrato común de todas las estrategias: reciben una instancia y devuelven una solución. */
public interface Estrategia {
    String nombre();
    Resultado resolver(Instancia ins);
    /** Indica si la estrategia garantiza teóricamente el óptimo global (false para heurísticas). */
    default boolean garantizaOptimo() { return true; }
}
