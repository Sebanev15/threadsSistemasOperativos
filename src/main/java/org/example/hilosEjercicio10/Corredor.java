package org.example.hilosEjercicio10;

public class Corredor extends Thread{
    private int pasosActuales;
    public Corredor(String nombre){
        super(nombre);
        pasosActuales = 0;
    }

    public void run(){
        while(pasosActuales < 100){
            try {
                Thread.sleep(400);
                int avance = (int) (Math.random() * 10) + 1;
                pasosActuales+= avance;
                System.out.println(this.getName() + " avanza " + avance + " -> Pasos: " + pasosActuales);
            } catch (InterruptedException e) {
                System.out.println(this.getName() + " ha sido interrumpido.");
            }
        }
        System.out.println(this.getName() + " ha llegado a la meta!");
    }

    public static void main(String[] args) {
        Corredor corredor1 = new Corredor("Corredor 1");
        Corredor corredor2 = new Corredor("Corredor 2");
        Corredor corredor3 = new Corredor("Corredor 3");

        corredor1.start();
        corredor2.start();
        corredor3.start();
    }
}
