import java.util.Arrays;

/** Heurística voraz: elige primero los objetos con mayor valor por unidad de peso. */
public class Voraz implements Estrategia {
    public String nombre() { return "Voraz"; }
    @Override public boolean garantizaOptimo() { return false; }

    public Resultado resolver(Instancia ins) {
        Integer[] orden = new Integer[ins.n];
        for (int i = 0; i < ins.n; i++) orden[i] = i;
        Arrays.sort(orden, (a, b) ->
                Long.compare((long) ins.valores[b] * ins.pesos[a], (long) ins.valores[a] * ins.pesos[b]));

        Resultado r = new Resultado(nombre());
        r.seleccion = new boolean[ins.n];
        int restante = ins.capacidad;
        for (int i : orden) {
            r.operaciones++;
            if (ins.pesos[i] <= restante) {
                r.seleccion[i] = true;
                restante -= ins.pesos[i];
                r.peso += ins.pesos[i];
                r.valor += ins.valores[i];
            }
        }
        return r;
    }
}
