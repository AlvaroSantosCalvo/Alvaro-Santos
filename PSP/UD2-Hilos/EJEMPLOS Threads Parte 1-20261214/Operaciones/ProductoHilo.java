package Operaciones;

import java.util.List;

public class ProductoHilo extends Thread {
    
    private List<Integer> lista_numeros;
    private int resultado;

    public ProductoHilo(List<Integer> lista_numeros){
        this.lista_numeros = lista_numeros;
        this.resultado = 0;
    }

    @Override
    public void run() {
        int mult = 1;
        for(Integer n : lista_numeros){
            mult *= n;
        }
        this.resultado = mult;
    }

    public int getResultado() {
        return resultado;
    }

}