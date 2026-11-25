package PracticaHilos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public class ColaPedidos {
    Queue<String> cola = new LinkedList<>();
    AtomicInteger procesados = new AtomicInteger();
    public void obtenerSiguientePedido() {
        while (true) {
            cola.poll();
            procesados.incrementAndGet();
        }
    }
}
