package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] produtos = new String[5];

        System.out.println("--- Cadastro de 5 Produtos ---");
        for (int i = 0; i < produtos.length; i++) {
            System.out.print("Nome do produto " + (i + 1) + ": ");
            produtos[i] = scanner.nextLine();
        }

        int opcao;
        do {
            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Listar todos os produtos");
            System.out.println("2. Buscar produto pelo nome");
            System.out.println("3. Mostrar quantidade de produtos cadastrados");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- Lista de Produtos ---");
                    for (int i = 0; i < produtos.length; i++) {
                        System.out.println("- " + produtos[i]);
                    }
                    break;

                case 2:
                    System.out.print("\nDigite o nome do produto para buscar: ");
                    String busca = scanner.nextLine();
                    boolean achou = false;
                    for (int i = 0; i < produtos.length; i++) {
                        if (produtos[i].equalsIgnoreCase(busca)) {
                            achou = true;
                            break;
                        }
                    }
                    if (achou) {
                        System.out.println("Produto encontrado no sistema!");
                    } else {
                        System.out.println("Produto NÃO encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("\nQuantidade total de produtos cadastrados: " + produtos.length);
                    break;

                case 0:
                    System.out.println("\nSaindo do sistema...");
                    break;

                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}