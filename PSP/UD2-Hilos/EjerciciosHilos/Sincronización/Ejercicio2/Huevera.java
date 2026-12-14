package Ejercicio2;

import java.util.List;

public class Huevera {
    private int tamano;
    private int ocupados;
    private int[] huecos_huevos; // 0 vacío, 1 ocupado
    List<Integer> lista_huevos;

    public Huevera(int tamano) {
        this.tamano = tamano;
        this.huecos_huevos = new int[tamano];
        this.ocupados = 0;
    }

    public synchronized void anadir_huevo() {
        if (this.ocupados == this.tamano) {
            try {
                System.out.println("DEMASIADOS HUEVOS, ME DUERMO.");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for (int i = 0; i < this.tamano; i++) {
            if (this.huecos_huevos[i] == 0) {
                this.huecos_huevos[i] = 1;
                this.ocupados++;
                System.out.println("Total : " + this.ocupados);
                notify();
                break;
            }
        }
    }

    public synchronized void quitar_huevo() {
        if (this.ocupados == 0) {
            try {
                System.out.println("NO HAY HUEVOS.");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for (int i = 0; i < this.tamano; i++) {
            if (this.huecos_huevos[i] == 0) {
                this.huecos_huevos[i] = 0;
                this.ocupados--;
                System.out.println("Total : " + this.ocupados);
                notify();
                break;
            }
        }
    }

}
