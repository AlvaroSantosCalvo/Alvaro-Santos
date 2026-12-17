package Ejercicio2;

import java.util.List;
import java.util.concurrent.locks.Lock;

public class Galgo extends Thread {

    private String nombre;
    private final double distancia;
    private final List<String> clasificacion; // recurso compartido
    private final Lock lock; // candado para el recurso.

    public Galgo(String nombre, double distancia, List<String> clasificacion, Lock lock) {
        this.nombre = nombre;
        this.distancia = distancia;
        this.clasificacion = clasificacion;
        this.lock = lock;
    }

    @Override
    public void run() {
        int distanciaRecorrida = 0;
        while (distanciaRecorrida < distancia) {
            try {
                double vuelta = (distancia * Math.random());
                Thread.sleep((long) vuelta);
                distanciaRecorrida += vuelta;
            } catch (InterruptedException e) {
                System.out.println("El galdo se cayó");
            }
        }

        // El galgo ha llegado a la meta.
        lock.lock();
        try {
            this.clasificacion.add(this.nombre);
            System.out.println("[" + this.clasificacion.size() + "]" + this.nombre);
        } catch (Exception e) {
            System.out.println("Clasificación erronea.");
        } finally {
            lock.unlock();
        }
    }
}
