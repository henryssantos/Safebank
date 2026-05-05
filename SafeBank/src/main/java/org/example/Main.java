package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cadastro da Conta 1 ===");
        System.out.print("Titular: ");
        String titular1 = sc.nextLine();

        System.out.print("Número da conta: ");
        int num1 = sc.nextInt();
        sc.nextLine();

        Conta conta1 = new Conta(titular1, num1);

        System.out.println("\n=== Cadastro da Conta Corrente ===");
        System.out.print("Titular: ");
        String titular2 = sc.nextLine();

        System.out.print("Número da conta: ");
        int num2 = sc.nextInt();

        System.out.print("Limite cheque especial: ");
        double limite = sc.nextDouble();

        ContaCorrente cc1 = new ContaCorrente(titular2, num2, limite);

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Transferir PIX");
            System.out.println("5 - Ver saldo");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch(opcao){
                case 1:
                    System.out.print("Valor: ");
                    double valorDep = sc.nextDouble();
                    conta1.depositar(valorDep);
                    break;

                case 2:
                    System.out.print("Valor: ");
                    double valorSaq = sc.nextDouble();
                    conta1.sacar(valorSaq);
                    break;

                case 3:
                    System.out.print("Valor: ");
                    double valorTransf = sc.nextDouble();
                    conta1.transferir(valorTransf, cc1);
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Chave PIX: ");
                    String chave = sc.nextLine();

                    System.out.print("Valor: ");
                    double valorPix = sc.nextDouble();
                    conta1.transferir(valorPix, cc1, chave);
                    break;

                case 5:
                    System.out.println("Saldo Conta 1: " + conta1.getSaldo());
                    System.out.println("Saldo Conta Corrente: " + cc1.getSaldo());
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while(opcao != 0);

        sc.close();
    }
}