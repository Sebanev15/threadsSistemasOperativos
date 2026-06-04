package org.example.hilosEjercicio8;

public class saludoRunnable implements Runnable{
    private final String nombre;
    public saludoRunnable(String nombre){
        this.nombre = nombre;
    }
    public void run(){
        SaludoHilo saludo1 = new SaludoHilo(nombre);
        SaludoHilo saludo2 = new SaludoHilo(nombre);
        SaludoHilo saludo3 = new SaludoHilo(nombre);
        saludo1.start();
        saludo2.start();
        saludo3.start();
    }

    public static void main(String[] args) {
        saludoRunnable saludo = new saludoRunnable("Sebastian");
        Thread hilo = new Thread(saludo);
        hilo.start();
    }
}
