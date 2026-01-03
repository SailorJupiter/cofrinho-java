package trabalhoUninter;
import java.util.Scanner;
import java.time.LocalDate;

public class Principal {

    public static void main(String[] args) {

        LocalDate hoje = LocalDate.now();   // data atual
        Scanner sc = new Scanner(System.in); // Scanner para entrada do usuário
        Cofrinho cofrinho = new Cofrinho();  // criar um novo cofrinho

        int opcao = -1; 

        while (opcao != 0) {
            // menu principal
            System.out.println("\nTaxa de conversão referente ao dia: " + hoje);
            System.out.println("Bem vindo ao Cofrinho!");
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Remover Moeda");
            System.out.println("3 - Listar Moedas");
            System.out.println("4 - Total Convertido");
            System.out.println("0 - Sair do Cofrinho");

            opcao = sc.nextInt();
            // menu para adicionar moedas
            if (opcao == 1) { 
                System.out.println("Escolha o tipo de moeda que deseja adicionar:");
                System.out.println("1 - Dólar");
                System.out.println("2 - Euro");
                System.out.println("3 - Real");
                System.out.println("0 - Voltar ao menu principal");
                int tipoMoeda = sc.nextInt();
                // loop para adicionar várias moedas
                while (tipoMoeda != 0) {
                    System.out.println("Digite o valor da moeda:");
                    double valor = sc.nextDouble();

                    if (tipoMoeda == 1) {
                        cofrinho.adicionar(new Dolar(valor));
                    } else if (tipoMoeda == 2) {
                        cofrinho.adicionar(new Euro(valor));
                    } else if (tipoMoeda == 3) {
                        cofrinho.adicionar(new Real(valor));
                    } else {
                        System.out.println("Opção inválida. Tente novamente.");
                    }

                    System.out.println("\n1 - Dólar");
                    System.out.println("2 - Euro");
                    System.out.println("3 - Real");
                    System.out.println("0 - Voltar ao menu");

                    tipoMoeda = sc.nextInt();
                }
            }
            // menu para remover moedas
            else if (opcao == 2) {
                System.out.println("Escolha o tipo de moeda que deseja remover:");
                System.out.println("1 - Dólar");
                System.out.println("2 - Euro");
                System.out.println("3 - Real");
                System.out.println("0 - Voltar ao menu principal");
                int tipoMoeda = sc.nextInt();
                // loop para remover várias moedas
                while (tipoMoeda != 0) {
                    System.out.println("Digite o valor da moeda:");
                    double valor = sc.nextDouble();

                    if (tipoMoeda == 1) {
                        cofrinho.remover(new Dolar(valor));
                    } else if (tipoMoeda == 2) {
                        cofrinho.remover(new Euro(valor));
                    } else if (tipoMoeda == 3) {
                        cofrinho.remover(new Real(valor));
                    } else {
                        System.out.println("Opção inválida. Tente novamente.");
                    }

                    System.out.println("\n1 - Dólar");
                    System.out.println("2 - Euro");
                    System.out.println("3 - Real");
                    System.out.println("0 - Voltar ao menu");

                    tipoMoeda = sc.nextInt();
                }
            }
            // listar moedas
            else if (opcao == 3) {
                cofrinho.listar();
            }
            // total convertido
            else if (opcao == 4) {
                double total = cofrinho.totalConvertido();
                System.out.printf("Total convertido em Reais: R$ %.2f%n", total);
            }
            // sair do cofrinho
            else if (opcao == 0) {
                System.out.println("Fechando cofrinho.");
            }

            else {
                System.out.println("Opção inválida. Tente novamente.");
     
            }
        }
    }
}