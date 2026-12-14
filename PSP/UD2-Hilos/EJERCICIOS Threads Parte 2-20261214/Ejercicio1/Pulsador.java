package Ejercicio1;
public class Pulsador extends Thread {
    
    private String name;
    private final Contador c;

    public Pulsador(Contador c){
        this.c = c;
    }

    @Override
    public void run() {

        for (int i = 0; i < 1000; i++){
            
            this.c.incrementar();
            
            
        }

        
    }

}
