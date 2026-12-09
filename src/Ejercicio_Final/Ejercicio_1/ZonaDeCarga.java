package Ejercicio_Final.Ejercicio_1;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;

public class ZonaDeCarga{
    static Random r = new Random();
    static int limite = 5;
    static Queue<String> cola = new ArrayBlockingQueue<>(limite);
    private static volatile boolean estado = true;

    public synchronized void añadirPedido(String pedido) throws InterruptedException {
        while (cola.size() >= limite && estado) {
            wait();
        }
        if (!estado) return;
        cola.offer(pedido);
        notifyAll();
    }
    public synchronized String retirarPedido() throws InterruptedException {
        while (cola.isEmpty() && estado) {
            wait();
        }
        String pedido = cola.remove();
        notifyAll();
        return pedido;
    }
}
