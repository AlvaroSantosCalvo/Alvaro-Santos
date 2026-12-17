package Ejercicio_Huevera;

public class Main {
    public static void main(String[] args) {

        Huevera h = new Huevera(6);
        Productor productor = new Productor(h);
        Consumidor consumidor = new Consumidor(h);

        consumidor.start();

        try {
                Thread.sleep((long) (3000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        productor.start();
        
        
    }
}
