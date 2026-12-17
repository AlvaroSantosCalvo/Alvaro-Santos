package Ejercicio_Huevera;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Huevera_Lock {
    private int tamano;
    private Deque<Integer> huecos_huevos;

    private Lock candado = new ReentrantLock();
    private Condition condicion = candado.newCondition();

    public Huevera_Lock(int tamano) {
        this.tamano = tamano;
        this.huecos_huevos = new ArrayDeque<>();
    }

    public void anadir_huevo() {

        candado.lock();

        try {
            if (this.huecos_huevos.size() == this.tamano) {
                System.out.println("DEMASIADOS HUEVOS, ME DUERMO.");
                condicion.await();
            }
            this.huecos_huevos.push(1);
            System.out.println("Total : " + this.huecos_huevos.size());
            condicion.signal();
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            candado.unlock();
        }

    }

    public void quitar_huevo() {

        candado.lock();

        try {
            if (this.huecos_huevos.size() == 0) {
                System.out.println("NO HAY HUEVOS.");
                condicion.await();
            }
            this.huecos_huevos.pop();
            System.out.println("Total : " + this.huecos_huevos.size());
            condicion.signal();
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            candado.unlock();
        }
    }
}
