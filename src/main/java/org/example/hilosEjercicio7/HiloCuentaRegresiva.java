package org.example.hilosEjercicio7;

import org.example.hilosEjercicio6.HiloDeposito;

public class HiloCuentaRegresiva extends Thread{
    public HiloCuentaRegresiva(String name){
        super(name);
    }

    public void run(){
        for(int i = 5; i >= 0; i--){
            System.out.println(this.getName()+ ": " +i);
            try {
                Thread.sleep(1000); // Pausa de 1 segundo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args){
        HiloCuentaRegresiva t1 = new HiloCuentaRegresiva("Hilo 1");
        HiloCuentaRegresiva t2 = new HiloCuentaRegresiva("Hilo 2");
        HiloCuentaRegresiva t3 = new HiloCuentaRegresiva("Hilo 3");
        t1.start();
        t2.start();
        t3.start();

    }
}
