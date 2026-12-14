public class Media extends  Thread{

    private static int [] array;
    private int inicio, fin;
    private double miResultado;

    public Media(int inicio, int fin){
        this.inicio = inicio;
        this.fin = fin;
        this.miResultado = 0;
    }

    @Override
    public void run() {
        for (int i = this.inicio; i < this.fin; i++){
            this.miResultado += array[i];
        }
        this.miResultado = this.miResultado / (fin - inicio);
    }

    public double getMiResultado() {
        return miResultado;
    }

    public static void setArray(int[] array) {
        Media.array = array;
    }
}
