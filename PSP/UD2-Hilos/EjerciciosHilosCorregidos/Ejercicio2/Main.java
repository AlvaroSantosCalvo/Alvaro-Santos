package EjerciciosHilosCorregidos.Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        int[] array = { 10, 1, 4, 2, 39, 23, 3, 21, 22 };

        int numeroHilos = 3;

        minMax(numeroHilos, array);

        /* // Fijo en 2 hilos 
        int longitud = array.length;
        int paraCadaHilo = longitud / numeroHilos;

        int [] array1 = new int[paraCadaHilo]; // 10, 1 , 4
        int [] array2 = new int[paraCadaHilo]; // 2, 39, 23

        for (int i = 0; i < array1.length; i++){
        array1[i] = array[i];
        }

        for (int i = 0; i < array2.length; i++){
        array2[i] = array[i + paraCadaHilo];
        }

        HiloMaxMin hilo = new HiloMaxMin(array1);
        HiloMaxMin hilo2 = new HiloMaxMin(array2);

        hilo.start();
        hilo2.start();
        try {
        hilo.join();
        hilo2.join();
        } catch (InterruptedException e) {
        e.printStackTrace();
        }

        System.out.println("Maximo: " + hilo.getMaximo());
        System.out.println("Minimo: " + hilo.getMinimo());
        System.out.println("Maximo: " + hilo2.getMaximo());
        System.out.println("Minimo: " + hilo2.getMinimo()); */
    }

    // Hilos variables, resultados individuales
    public static void minMax(int nHilos, int[] array) {

        int longitud = array.length;
        int paraCadaHilo = longitud / nHilos;

        List<HiloMaxMin> misHilos = new ArrayList<>();
        for (int i = 0; i < nHilos; i++) {
            int[] arrayIndividual = new int[paraCadaHilo];
            // rellenamos el array individual
            for (int j = 0; j < arrayIndividual.length; j++) {
                arrayIndividual[j] = array[j + paraCadaHilo * i];
            }
            HiloMaxMin hilo = new HiloMaxMin(arrayIndividual);
            misHilos.add(hilo);
        }

        for (HiloMaxMin hilo : misHilos) {
            hilo.start();
        }

        System.out.println("Esperando hilos................");

        for (HiloMaxMin hilo : misHilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Calculos terminados................");

        int maximoGlobal = 0;
        int minimoGlobal = 0;

        for (HiloMaxMin hilo : misHilos) {
            System.out.println("Maximo: " + hilo.getMaximo());
            System.out.println("Minimo: " + hilo.getMinimo());
        }

    }

}
