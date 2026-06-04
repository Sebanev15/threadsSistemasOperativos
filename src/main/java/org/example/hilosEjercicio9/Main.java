package org.example.hilosEjercicio9;

public class Main{
    public static void main(String[] args) {
        SegundoHilos t1 = new SegundoHilos("Reloj 1");
        SegundoHilos2 t2 = new SegundoHilos2("Reloj 2");
        SegundoHilos3 t3 = new SegundoHilos3("Reloj 3");
        t1.start();
        t2.start();
        t3.start();
    }
}
