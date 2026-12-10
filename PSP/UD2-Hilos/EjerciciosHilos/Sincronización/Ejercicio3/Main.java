package Ejercicio3;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Medico m = new Medico();

        Paciente p1 = new Paciente("Dani", m, Prioridad.GRAVE);
        Paciente p2 = new Paciente("Jaime", m, Prioridad.LEVE);
        Paciente p3 = new Paciente("Carlos", m, Prioridad.MODERADA);

        List<Paciente> pacientes = List.of(p1, p2, p3);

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
        System.out.println();
    }
}
