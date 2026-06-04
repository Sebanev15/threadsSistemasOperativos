package org.example.hilosEjercicio9;

public class SegundoHilos2 extends Thread{
    private int segundos;
    public SegundoHilos2(String name){
        super(name);
        segundos = 0;
    }

    public void run(){
        while(segundos < 10){
            try {
                Thread.sleep(1500);
                segundos++;
                System.out.println(this.getName() + " -> " + segundos);
            } catch (InterruptedException e) {
                System.out.println(this.getName() + " ha sido interrumpido.");
            }
        }
        System.out.println(this.getName() + " Ha finalizado");
    }
}
