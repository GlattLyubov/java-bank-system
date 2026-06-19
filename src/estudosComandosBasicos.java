package src;
import java.util.Scanner;

class Solution {
    
    static double saldo = 1000.00;  // Variável de classe para armazenar o saldo

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("\n===== Banco JavaTest =====");
            System.out.println("1 - Cosultar Saldo.");
            System.out.println("2 - Depositar.");
            System.out.println("3 - Sacar.");
            System.out.println("0 - Sair");
            System.out.println("=======================\n");
            System.out.print("Escolha uma opção: ");

            option = input.nextInt();
            switch (option) {
                
                case 1:
                    consultarSaldo();
                    break;
                
                case 2:
                    depositarDinheiro(input);
                    break;

                case 3:
                    sacarDinheiro(input);
                    break;

                case 0:
                    System.out.println("\nSaindo do Sistema.\n");
                    break;
                
                default:
                    System.out.println("\nInvalid Option! Please, try again...\n");

            }
        } while (option != 0);
        

        input.close();

    }

    static void consultarSaldo() {
    System.out.printf("%nSaldo na conta: R$ %.2f%n", saldo);
    }

    static void depositarDinheiro(Scanner input) {
        System.out.print("\nDigite o valor do depósito: ");
        double valor = input.nextDouble();
        if (valor <= 0) {
            System.out.println("Erro: valor do depósito deve ser maior que zero.");
        } else {
            saldo += valor;
            System.out.printf("%nDepósito de R$ %.2f realizado com sucesso!", valor);
            System.out.printf("%nSaldo atual: R$ %.2f%n", saldo);
        }
    }

    static void sacarDinheiro(Scanner input) {
        System.out.print("\nDigite o valor do saque: ");
        double valor = input.nextDouble();
        if (valor <= 0) {
            System.out.println("\nErro: valor do saque deve ser maior que zero.\n");
        } else if (valor > saldo) {
            System.out.println("\nSaldo insuficiente.\n");
        } else {
            saldo -= valor;
            System.out.printf("%nSaque de R$ %.2f realizado com sucesso!", valor);
            System.out.printf("%nSaldo atual: R$ %.2f%n", saldo);
        }
    }
   
}