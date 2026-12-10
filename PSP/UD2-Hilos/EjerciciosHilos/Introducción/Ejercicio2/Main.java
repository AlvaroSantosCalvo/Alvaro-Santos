package Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        int[] array = { 1, 4, 9, 2, 10, 76 };

        int numThreads = 2;

        int max = calculateMax(array, numThreads);
        int min = calculateMin(array, numThreads);

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }

    public static int calculateMax(int[] array, int numThreads) {

        int maximo = -100000;
        int contador = 0;
        int porcionIndividual = array.length / numThreads;
        List<HiloMaxMin> misHilos = new ArrayList<>();

        for (int n = 0; n < numThreads; n++) {
            int[] arrayIndividual = new int[porcionIndividual];
            for (int i = 0; i < porcionIndividual; i++) {
                arrayIndividual[i] = array[i + contador];
            }
            contador = contador + porcionIndividual;
            HiloMaxMin hilo = new HiloMaxMin(arrayIndividual);
            misHilos.add(hilo);
            hilo.start();
        }
        for (HiloMaxMin hilo : misHilos) {
            try {
                hilo.join();
                int maximoAux = hilo.getMaximo();
                if (maximoAux > maximo) {
                    maximo = maximoAux;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return maximo;
    }

    public static int calculateMin(int[] array, int numThreads) {

        int minimo = 100000;
        int contador = 0;
        int porcionIndividual = array.length / numThreads;
        List<HiloMaxMin> misHilos = new ArrayList<>();

        for (int n = 0; n < numThreads; n++) {
            int[] arrayIndividual = new int[porcionIndividual];
            for (int i = 0; i < porcionIndividual; i++) {
                arrayIndividual[i] = array[i + contador];
            }
            contador = contador + porcionIndividual;
            HiloMaxMin hilo = new HiloMaxMin(arrayIndividual);
            misHilos.add(hilo);
            hilo.start();
        }
        for (HiloMaxMin hilo : misHilos) {
            try {
                hilo.join();
                int minimoAux = hilo.getMinimo();
                if (minimoAux < minimo) {
                    minimo = minimoAux;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return minimo;
    }
}
