package org.example;

public class Conta {
    private String titular;
    private int numeroConta;
    private double saldo;

    public Conta(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    public Conta(){}

    public String getTitular() {
        return titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public boolean sacar(double valor){
        if(valor > 0.0 && valor <= saldo){
            saldo -=valor;
            return true;
        }else{
            System.out.println("Valor incorreto!");
            return false;
        }
    }

    public void depositar(double valor){
        if(valor > 0){
            saldo+=valor;
        }else {
            System.out.println("Valor incorreto!");
        }
    }

    public void transferir(double valor, Conta destino){
        if(sacar(valor)){
            destino.depositar(valor);
            System.out.println("Transferencia de R$: "+ valor + "realizada com sucesso!");
        }else{
            System.out.println("Saldo insuficiente");
        }
    }

    public void transferir(double valor, Conta destino, String chavePix){
        if(sacar(valor)){
            destino.depositar(valor);
            System.out.println("Pix de R$: "+ valor +
                    "Enviado para chave: "+ chavePix);
        }
    }

    public void transferir(double valor, Conta destino, boolean isTed){
        double taxa = 5.0;

        if(isTed){

            if(sacar(valor + taxa)){
                destino.depositar(valor);
                System.out.println("TED realizada com taxa de R$ "+ taxa);
            }else {
                System.out.println("ERRO");
            }

        }else{
            System.out.println("Tente outra forma de pagamento!");
        }

    }

}
