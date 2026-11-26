package PracticaHilos;

import java.util.Random;

public class ProcesadorPedidos implements Runnable {
    static Random r = new Random();
    @Override
    public void run() {
        String pedido;
        while ((pedido = ColaPedidos.obtenerSiguientePedido()) != null) {
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Procesando " + pedido);
            try {
                Thread.sleep(r.nextInt(50, 201));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            ColaPedidos.registrarPedidoTerminado();
        }
        System.out.println(Thread.currentThread().getName() + " ha terminado su turno.");
    }
}
