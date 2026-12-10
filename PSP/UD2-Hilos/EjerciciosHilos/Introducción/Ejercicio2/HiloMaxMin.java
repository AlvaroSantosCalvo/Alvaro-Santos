package Ejercicio2;

public class HiloMaxMin extends Thread {

    private int maximo;
    private int minimo;
    private int[] array;

    public HiloMaxMin(int[] array) {
        this.array = array;
    }

    @Override
    public void run() {
        this.minimo = this.array[0];
        this.maximo = this.array[0];

        for (int i = 0; i < this.array.length; i++) {
            int valor = this.array[i];
            if (valor <= this.minimo) {
                this.minimo = valor;
            }
            if (valor >= this.maximo) {
                this.maximo = valor;
            }
        }
    }

    public int getMaximo() {
        return maximo;
    }

    public int getMinimo() {
        return minimo;
    }

    public int[] getArray() {
        return array;
    }
}
