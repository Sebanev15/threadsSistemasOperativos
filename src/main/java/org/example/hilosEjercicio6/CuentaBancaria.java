package org.example.hilosEjercicio6;

public class CuentaBancaria{
    private int saldo;
    private String nombre;

    public int getSaldo() {
        return saldo;
    }

    public String getNombre() {
        return nombre;
    }

    public CuentaBancaria(int saldo, String nombre){
        this.saldo = Math.max(saldo, 0);
        this.nombre = nombre;
    }

    public void retiro(int retiro) throws InterruptedException {
        int valor = saldo-retiro;
        if(valor>=0){
            HiloRetiro hiloRetiro = new HiloRetiro(retiro, this);
            hiloRetiro.start();
            hiloRetiro.join();
            saldo = hiloRetiro.saldo;
        }else {
            System.out.println("Saldo insuficiente para el retiro");
        }

    }

    public void consulta() throws InterruptedException {
        HiloConsulta hiloConsulta = new HiloConsulta(this);
        hiloConsulta.start();
        hiloConsulta.join();
    }

    public void deposito(int deposito) throws InterruptedException {
        if(deposito>0){
            HiloDeposito hiloDeposito = new HiloDeposito(deposito, this);
            hiloDeposito.start();
            hiloDeposito.join();
            saldo = hiloDeposito.saldo;
        }else {
            System.out.println("Valor de deposito no valido");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        CuentaBancaria cliente1 = new CuentaBancaria(100, "Cliente1");
        CuentaBancaria cliente2 = new CuentaBancaria(100, "Cliente2");

        cliente1.consulta();
        cliente2.consulta();
        cliente1.deposito(50);
        cliente1.retiro(30);
        cliente2.retiro(70);
        cliente2.deposito(40);
    }

}
