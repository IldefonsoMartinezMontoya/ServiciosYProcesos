package Ejercicio_Final.Ejercicio_1;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class Operario implements Runnable{
    static Random r = new Random();
    private final ZonaDeCarga zona;
    AtomicInteger ids =  new AtomicInteger(1);
    public Operario(ZonaDeCarga zona) {
        this.zona = zona;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int id = ids.getAndIncrement();
            try {
                zona.retirarPedido();
                if (i < 9) {
                    Thread.sleep(ThreadLocalRandom.current().nextInt(200, 501));
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
