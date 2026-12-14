package Ejercicio3;
public class Paciente extends Thread{
    
    private String nombre;
    private final Medico medico;
    private Prioridad prioridad;

    public Paciente(String nombre, Medico medico, Prioridad prioridad){
        this.nombre = nombre;
        this.medico = medico;
        this.prioridad = prioridad;
    }

    @Override
    public void run() {
        System.out.println("Entrando en urgencias.... " + this.nombre + " con un problema " + this.prioridad);
        this.medico.atender(this.prioridad);
        System.out.println("Saliendo de urgencias.... " + this.nombre + " curado");
    }
}
