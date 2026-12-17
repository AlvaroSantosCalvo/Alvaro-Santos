package Ejercicio_Huevera;

import java.util.Stack;

public class Huevera_List_B {
    private int tamano;
    private Stack<Integer> huecos_huevos; //Deque<Integer> version nueva

    public Huevera_List_B(int tamano) {
        this.tamano = tamano;
        this.huecos_huevos = new Stack<>();//new ArrayDeque;
    }

    public synchronized void anadir_huevo() {
        if (this.huecos_huevos.size() == this.tamano) {
            try {
                System.out.println("DEMASIADOS HUEVOS, ME DUERMO.");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.huecos_huevos.push(1);
        System.out.println("Total : " + this.huecos_huevos.size());
        notify();
    }

    public synchronized void quitar_huevo() {
        if (this.huecos_huevos.size() == 0) {
            try {
                System.out.println("NO HAY HUEVOS.");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.huecos_huevos.pop();
        System.out.println("Total : " + this.huecos_huevos.size());
        notify();
    }

}
