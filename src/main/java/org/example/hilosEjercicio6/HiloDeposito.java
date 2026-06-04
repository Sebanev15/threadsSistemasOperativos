package org.example.hilosEjercicio6;

public class HiloDeposito extends Thread{
    
    private final int deposito;
    int saldo;
    public HiloDeposito(int deposito, CuentaBancaria cuenta){
        super(String.valueOf(cuenta.getNombre()));
        saldo = cuenta.getSaldo();
        this.deposito = deposito;
    }

    public void deposito(){
        this.saldo += deposito;
        System.out.println(this.getName() + " deposito $" + deposito + " -> Saldo = $" + saldo);
    }
    public void run(){
        deposito();
    }
}
