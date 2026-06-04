package org.example.hilosEjercicio8;

public class SaludoHilo extends Thread{
    public SaludoHilo(String nombre){
        super(nombre);
    }
    private void saludo() {
        System.out.println("Hola, soy un hilo de " + this.getName());
    }
    public void run(){
        saludo();
    }
}
