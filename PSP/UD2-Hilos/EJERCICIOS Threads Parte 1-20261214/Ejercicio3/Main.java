package RandomNumbers;

import java.util.ArrayList;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        
        int N = 100;
        int H = 5;

        int [] arrayFinal = generateRandomNumbers(N, H);
        for(int i = 0 ; i<arrayFinal.length; i++){
            System.out.println("Numero : " + arrayFinal[i]);
        }
    }

    public static int[] generateRandomNumbers(int numNumbers, int numThreads){
        int [] array = new int[numNumbers];
        RandomNumberThread.setArray(array);
        int cadaUno = numNumbers / numThreads;

        List<RandomNumberThread> hilos= new ArrayList<>();
        for(int i=0; i<numThreads; i++){
            RandomNumberThread hilo =  new RandomNumberThread(cadaUno*i, cadaUno*(i+1));
            hilo.start();
            hilos.add(hilo);
        }

        for (RandomNumberThread hiloLista : hilos) {
            try {
                hiloLista.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return RandomNumberThread.getArray();
    }

}
