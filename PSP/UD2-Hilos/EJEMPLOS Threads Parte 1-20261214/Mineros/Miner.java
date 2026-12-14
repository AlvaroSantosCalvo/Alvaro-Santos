package Threads;

class Miner extends Thread{

    String name;

    public Miner(String name){this.name = name;}

    @Override
    public void run() {
        int rdn = (int)(Math.random()*10);
        for(int i = 0; i < rdn; i++){
            System.out.println(this.name + " llevo " + i + " dias picando piedra.");
            int total = Thread.activeCount(); // int -> devuelve el numero de hilos activos
            System.out.println("[" + this.name + "] Hilos activos : " + total);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } 
        }
    }
}