package org.example.hilosEjercicio4;

public class HilosNumerosLetras implements Runnable {
    public int tipo;

    public HilosNumerosLetras(int tipo){
        this.tipo = tipo==1?tipo:tipo==2?tipo:-1;
    }

    @Override
    public void run() {
        if(tipo==1){
            imprimirNumeros();
        }else if(tipo==2){
            imprimirLetras();
        }
        else {
            System.out.println("TIPO NO ADMITIDO");
        }
    }

    private void imprimirNumeros(){
        for(int x=0; x<=30;x++){
            System.out.println(x);
        }
    }

    private void imprimirLetras() {
        for (char x = 'a'; x <= 'z'; x++) {
            System.out.println(x);
        }
    }

    public static void main(String[] args){
        HilosNumerosLetras t1 = new HilosNumerosLetras(1);
        HilosNumerosLetras t2 = new HilosNumerosLetras(2);
        HilosNumerosLetras t3 = new HilosNumerosLetras(3);
        t1.run();
        t2.run();
        t3.run();
    }
}
