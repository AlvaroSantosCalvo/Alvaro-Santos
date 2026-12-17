package Ejercicio2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CarreraGalgos {
    public static void main(String[] args) {

        // Recursos compartidos. Clasificacion, Longitud y Candado
        List<String> clasificacion = new ArrayList<>();
        double distancia = 5000;
        Lock lock = new ReentrantLock();

        // Galgos
        Galgo g1 = new Galgo("1", distancia, clasificacion, lock);
        Galgo g2 = new Galgo("2", distancia, clasificacion, lock);
        Galgo g3 = new Galgo("3", distancia, clasificacion, lock);
        Galgo g4 = new Galgo("4", distancia, clasificacion, lock);

        List<Galgo> galgos = List.of(g1, g2, g3, g4);
        for (Galgo g : galgos) {
            g.start();
        }
        for (Galgo g : galgos) {
            try {
                g.join();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

}
