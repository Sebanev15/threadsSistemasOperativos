package org.example.hilosEjercicio5;

public class Contador implements Runnable{
    private int contador;
    private String nombre;
    private int limiteContador;

    public Contador(String nombre, int limiteContador){
        this.contador = 0;
        this.nombre = nombre;
        this.limiteContador = limiteContador;
    }
    @Override
    public void run() {
        while (contador < limiteContador) {
            contador++;
            System.out.println(nombre + ": " + contador);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Contador c1 = new Contador("Contador 1", 20);
        Contador c2 = new Contador("Contador 2", 10);
        Contador c3 = new Contador("Contador 3", -1);
        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        Thread t3 = new Thread(c3);
        t1.start();
        t2.start();
        t3.start();

    }
}
