package Threads;

public class Main {
    
    public static void main(String[] args) throws Exception {
        /*
        Thread.activeCount(); // int -> devuelve el numero de hilos activos
        Thread.currentThread(); // Thread -> devuelve el hilo activo en ese mismo instante
        Thread.sleep(500); // void -> duerme el hilo ese numero de ms
        */

        int total = Thread.activeCount(); // int -> devuelve el numero de hilos activos
        System.out.println("[MAIN] Hilos activos : " + total);
        
        Miner m1 = new Miner("Claudia");
        Miner m2 = new Miner("David");
        long time1 = System.currentTimeMillis();
        // Lanzo dos hilos nuevos en paralelo.
        m1.start();
        m2.start();
        // El codigo (la ejecucion) se bloquea hasta que terminen los hilos.
        m1.join();
        m2.join();

        total = Thread.activeCount(); // int -> devuelve el numero de hilos activos
        System.out.println("[MAIN] Hilos activos : " + total);

        long time2 = System.currentTimeMillis();
        long timeTotal = time2 - time1;
        System.out.println("Han tardado " + timeTotal + " ms.");
    }

}
