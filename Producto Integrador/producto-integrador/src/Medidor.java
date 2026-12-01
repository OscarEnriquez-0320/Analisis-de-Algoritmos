import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Mide tiempo (System.nanoTime) y memoria (bytes asignados por el hilo, vía ThreadMXBean) de cualquier estrategia,
 * valida que la solución sea factible y calcula la calidad frente a la mejor solución conocida.
 * Memoria: se usa "bytes asignados" porque es determinista; medir Runtime.totalMemory-freeMemory es ruidoso por el GC.
 */
public class Medidor {
    private static final com.sun.management.ThreadMXBean MX =
            (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    /** Una ejecución medida. */
    public static Resultado medir(Estrategia e, Instancia ins) {
        long id = Thread.currentThread().threadId();
        long m0 = MX.getThreadAllocatedBytes(id);
        long t0 = System.nanoTime();
        Resultado r = e.resolver(ins);
        r.tiempoNs = System.nanoTime() - t0;
        r.memoriaBytes = MX.getThreadAllocatedBytes(id) - m0;
        r.garantizaOptimo = e.garantizaOptimo();
        verificar(ins, r);
        return r;
    }

    /** Repite 'reps' veces y devuelve la ejecución de mediana (reduce ruido del JIT/GC). */
    public static Resultado medirMediana(Estrategia e, Instancia ins, int reps) {
        List<Resultado> lista = new ArrayList<>();
        for (int i = 0; i < reps; i++) lista.add(medir(e, ins));
        lista.sort((a, b) -> Long.compare(a.tiempoNs, b.tiempoNs));
        return lista.get(reps / 2);
    }

    /** Comprueba que la selección sea consistente con el valor/peso reportado y que respete la capacidad. */
    private static void verificar(Instancia ins, Resultado r) {
        int p = 0, v = 0;
        for (int i = 0; i < ins.n; i++) if (r.seleccion[i]) { p += ins.pesos[i]; v += ins.valores[i]; }
        if (p != r.peso || v != r.valor || p > ins.capacidad)
            throw new IllegalStateException("Solución inválida en " + r.estrategia);
    }

    /** calidad = valor / mejor valor conocido entre los resultados dados (1.0 = óptimo). */
    public static void asignarCalidad(List<Resultado> resultados) {
        int mejor = 0;
        for (Resultado r : resultados) mejor = Math.max(mejor, r.valor);
        for (Resultado r : resultados) r.calidad = mejor == 0 ? 1.0 : (double) r.valor / mejor;
    }
}
