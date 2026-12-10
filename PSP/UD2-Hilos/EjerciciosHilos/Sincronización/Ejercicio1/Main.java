package Ejercicio1;

public class Main {
    public static void main(String[] args) {

        Contador c = new Contador();

        Pulsador p1 = new Pulsador(c);
        Pulsador p2 = new Pulsador(c);
        Pulsador p3 = new Pulsador(c);

        p1.start();
        p2.start();
        p3.start();

        try {
            p1.join();
            p2.join();
            p3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println(c.getContador());
    }
}
