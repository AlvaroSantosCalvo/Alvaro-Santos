import java.util.List;

import Ejercicio1.Contador;
import Ejercicio1.Pulsador;
import Ejercicio3.Medico;
import Ejercicio3.Paciente;
import Ejercicio3.Prioridad;

public class Main {
    
    public static void main(String[] args) {
        ejercicio3();
    }


    public static void ejercicio3(){

        Medico m = new Medico();

        Paciente p1 = new Paciente("Dani", m, Prioridad.GRAVE);
        Paciente p2 = new Paciente("Jaime", m, Prioridad.LEVE);
        Paciente p3 = new Paciente("Carlos", m, Prioridad.MODERADA);

        List<Paciente> pacientes = List.of(p1, p2, p3);    
    
        for (Paciente p : pacientes){
            p.start();
        }

        for (Paciente p : pacientes){
            try {
                p.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    
    }


    public static void ejercicio1(){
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
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println(c.getContador());
    }

}
