package org.example.hilosEjercicio2;

public class ThreadImplementacion1 extends Thread{
    public ThreadImplementacion1(int segundos){
        super(String.valueOf(segundos));
    }

    public void run(){
        for(int i=0; i<Integer.parseInt(this.getName()); i++){
            System.out.println("hola mundo! Thread: " + getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadImplementacion1 t1= new ThreadImplementacion1(1);

        ThreadImplementacion1 t2= new ThreadImplementacion1(2);

        ThreadImplementacion1 t3= new ThreadImplementacion1(3);

        ThreadImplementacion1 t4= new ThreadImplementacion1(4);

        ThreadImplementacion1 t5= new ThreadImplementacion1(6);

        ThreadImplementacion1 t6= new ThreadImplementacion1(5);

        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();
        t3.join();
        t4.start();
        t4.join();
        t5.start();
        t5.join();
        t6.start();
        t6.join();
        System.out.println("FIN");
    }
}
