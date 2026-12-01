/** Contrato común de todas las estrategias: reciben una instancia y devuelven una solución. */
public interface Estrategia {
    String nombre();
    Resultado resolver(Instancia ins);
}
