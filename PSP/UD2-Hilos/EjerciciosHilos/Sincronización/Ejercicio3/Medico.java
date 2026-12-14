package Ejercicio3;

public class Medico {

    public Medico() {
    }

    public synchronized void atender(Prioridad prioridad){
        int time = 0;
        switch (prioridad) {
            case Prioridad.LEVE:
                time = 1000;
            break;
            case Prioridad.MODERADA:
                time = 3000;
            break;
            case Prioridad.GRAVE:
                time = 5000;
            break;
        }
        try {
            System.out.println("Trabajando en lo mejor para ti.........");
            Thread.sleep(time);
            System.out.println("Te doy el alta.........");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
