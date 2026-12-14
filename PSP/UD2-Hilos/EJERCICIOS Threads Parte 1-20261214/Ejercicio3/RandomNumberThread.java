package RandomNumbers;

public class RandomNumberThread extends Thread {
    
    private int inicio, finNoIncluido;
    private static int [] array;

    public RandomNumberThread(int inicio, int fin){
        this.inicio = inicio;
        this.finNoIncluido = fin;
    }

    public static void setArray(int[] array) {
        RandomNumberThread.array = array;
    }

    @Override
    public void run() {
        for (int i = this.inicio; i < this.finNoIncluido; i++){
            array[i] = (int) (Math.random()*10);
        }
    }

    public static int[] getArray() {
        return array;
    }

}
