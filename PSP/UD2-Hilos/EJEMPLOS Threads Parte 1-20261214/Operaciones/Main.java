package Operaciones;

import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        
        List<Integer> lista_numeros = List.of(1, 2, 3, 4, 5, 6);

        SumaHilo sHilo = new SumaHilo(lista_numeros);
        ProductoHilo pHilo = new ProductoHilo(lista_numeros);

        List<Thread> hilos = List.of(sHilo, pHilo);
        hilos.forEach(h -> h.start());
        
        // espero a que acaben mis hilos
        for (Thread h : hilos){
            try {
                h.join();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        
        int suma = sHilo.getResultado();
        int producto = pHilo.getResultado();

        int resta = producto - suma;
        System.out.println(resta);
    }

}
