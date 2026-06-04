package org.example.hilosEjercicio3;


public class ThreadImplementacion3 extends Thread{
    public static int valor;
    public ThreadImplementacion3(int segundos){
        super(String.valueOf(segundos));
        valor = segundos;
    }

    public void run(){
        for(int i=0; i<5000; i++){
            valor++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        valor=0;
        ThreadImplementacion3 t1= new ThreadImplementacion3(valor);
        ThreadImplementacion3 t2= new ThreadImplementacion3(valor);
        ThreadImplementacion3 t3= new ThreadImplementacion3(valor);
        ThreadImplementacion3 t4= new ThreadImplementacion3(valor);

        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();
        t3.join();
        t4.start();
        t4.join();
        System.out.println("Valor: " + valor);
    }
}
