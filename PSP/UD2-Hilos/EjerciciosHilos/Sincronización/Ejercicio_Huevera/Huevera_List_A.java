package Ejercicio_Huevera;

import java.util.ArrayList;
import java.util.List;

public class Huevera_List_A {
    private int tamano;
    private int ocupados;
    private List<Integer> huecos_huevos; // 0 vacío, 1 ocupado

    public Huevera_List_A(int tamano) {
        this.tamano = tamano;
        this.huecos_huevos = new ArrayList<>();
        int hueco_vacio = 0;
        for (int i = 0; i < tamano; i++) {
            this.huecos_huevos.add(hueco_vacio);
        }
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
            if (this.huecos_huevos.get(i) == 0) {
                this.huecos_huevos.set(i, 1);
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
            if (this.huecos_huevos.get(i) == 0) {
                this.huecos_huevos.set(i, 1);
                this.ocupados--;
                System.out.println("Total : " + this.ocupados);
                notify();
                break;
            }
        }
    }

}
