package org.example;

public class ContaCorrente extends Conta{
    private double limiteChequeEspecial;

    public ContaCorrente(String titular, int numeroConta, double limiteChequeEspecial) {
        super(titular, numeroConta);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    @Override
    public boolean sacar(double valor) {
        double saldoDisponivel = getSaldo() + limiteChequeEspecial;

        if(valor > 0 && valor <= saldoDisponivel){
            super.depositar(-valor);
            return true;
        }else{
            System.out.println("Erro!!");
            return false;
        }
    }
}
