package Ejercicio_Huevera;

public class Productor extends Thread {
    private final Huevera huevera;

    public Productor(Huevera huevera) {
        this.huevera = huevera;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("[Productor]  Quiro añadir un huevo.");
            this.huevera.anadir_huevo();
            System.out.println("[Productor]  +Huevo añadido.");
            try {
                Thread.sleep((long) (Math.random() * 1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
