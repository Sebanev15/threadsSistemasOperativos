package org.example.hilosEjercicio6;

public class HiloRetiro extends Thread{
    private final int retiro;
    int saldo;
    public HiloRetiro(int retiro, CuentaBancaria cuenta){
        super(String.valueOf(cuenta.getNombre()));
        saldo = cuenta.getSaldo();
        this.retiro = retiro;
    }

    private void retiro(){
        saldo = saldo-retiro;
        System.out.println(this.getName() + " retiro $" + retiro + " -> Saldo = $" + saldo);
    }
    public void run(){
        retiro();
    }
}
