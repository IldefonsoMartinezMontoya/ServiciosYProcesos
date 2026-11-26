package PracticaHilos;

public class Main {
    static void main() {
        ColaPedidos.añadirPedidos();
        Thread h1 = new Thread(new ProcesadorPedidos(), "Trabajador-1");
        Thread h2 = new Thread(new ProcesadorPedidos(), "Trabajador-2");
        Thread h3 = new Thread(new ProcesadorPedidos(), "Trabajador-3");
        h1.start();
        h2.start();
        h3.start();
        long inicio = System.nanoTime();
        try {
            h1.join();
            h2.join();
            h3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        long duracion = System.nanoTime() - inicio;
        System.out.print("Pedidos procesados: " + ColaPedidos.procesados.get() + " ");
        System.out.printf("Tiempo total: %.2f segundos%n",
                duracion / 1_000_000_000.0);
    }
}
