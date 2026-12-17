package Ejercicio_Huevera;

public class Consumidor extends Thread {
    private final Huevera huevera;

    public Consumidor(Huevera huevera) {
        this.huevera = huevera;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("[Consumidor] Quiro quitar un huevo.");
            this.huevera.quitar_huevo();
            System.out.println("[Consumidor] -Huevo quitado.");
            try {
                Thread.sleep((long) (3000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
