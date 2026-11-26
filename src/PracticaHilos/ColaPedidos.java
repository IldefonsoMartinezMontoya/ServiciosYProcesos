package PracticaHilos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public class ColaPedidos {
    static Queue<String> cola = new LinkedList<>();
    static AtomicInteger procesados = new AtomicInteger();
    static public void añadirPedidos() {
        for (int i = 1; i < 101; i++) {
            cola.offer("Pedido #" + i);
        }
    }
    static  String obtenerSiguientePedido() {
        return cola.poll();
    }

    static void registrarPedidoTerminado() {
        procesados.incrementAndGet();
    }
}
