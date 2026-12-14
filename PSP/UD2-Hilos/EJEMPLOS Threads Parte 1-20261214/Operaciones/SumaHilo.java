package Operaciones;

import java.util.List;

public class SumaHilo extends Thread {
    
    private List<Integer> lista_numeros;
    private int resultado;

    public SumaHilo(List<Integer> lista_numeros){
        this.lista_numeros = lista_numeros;
        this.resultado = 0;
    }

    @Override
    public void run() {
        int suma = 0;
        for(Integer n : lista_numeros){
            suma += n;
        }
        this.resultado = suma;
    }

    public int getResultado() {
        return resultado;
    }

}
