package org.example.hilosEjercicio1;


public class ThreadImplementacion2 extends Thread{
    public ThreadImplementacion2(int segundos){
        super(String.valueOf(segundos));
    }

    public void run(){
        for(int i=0; i<1000; i++){
            System.out.println(this.getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadImplementacion2 t0= new ThreadImplementacion2(0);
        ThreadImplementacion2 t1= new ThreadImplementacion2(1);

        t0.start();
        t1.start();
        System.out.println("FIN");
    }
}
