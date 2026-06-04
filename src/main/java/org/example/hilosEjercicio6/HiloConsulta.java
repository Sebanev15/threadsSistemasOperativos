package org.example.hilosEjercicio6;

public class HiloConsulta extends Thread{
    int saldo;
    public HiloConsulta(CuentaBancaria cuenta){
        super(String.valueOf(cuenta.getNombre()));
        saldo = cuenta.getSaldo();
    }

    private void consulta(){
        System.out.println(this.getName() + " consulta: Saldo = $" + saldo);
    }
    public void run(){
        consulta();
    }
}
