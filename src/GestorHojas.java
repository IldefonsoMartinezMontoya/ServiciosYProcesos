import java.util.ArrayList;
import java.util.List;

public class GestorHojas extends Thread {

    private static final List<String> lista = new ArrayList<>();

    @Override
    public void run() {
        while (true) {
            if (lista.size() >= 10) {
                lista.remove(0);
            }
            else if (lista.size() < 10) {
                lista.add(new String("Texto"));
            }

            for (String string : lista) {
                // Recorriendo la lista
            }
        }
    }

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            lista.add(new String("Texto"));
        }

        for (int i = 0; i < 100; i++) {
            new GestorHojas().start();
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i).toString());
        }
    }
}