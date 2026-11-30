package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] estoque = new int[3][5];

        System.out.println("--- Controle de Estoque (3 Lojas e 5 Produtos) ---");
        for (int i = 0; i < estoque.length; i++) {
            System.out.println("\nLoja " + (i + 1) + ":");
            for (int j = 0; j < estoque[i].length; j++) {
                System.out.print("Quantidade do produto " + (j + 1) + ": ");
                estoque[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\n--- Total de Produtos por Loja ---");
        int maiorEstoqueLoja = -1;
        int lojaComMaisProdutos = -1;

        for (int i = 0; i < estoque.length; i++) {
            int totalLoja = 0;
            for (int j = 0; j < estoque[i].length; j++) {
                totalLoja += estoque[i][j];
            }
            System.out.println("Loja " + (i + 1) + " tem o total de " + totalLoja + " produtos.");

            if (totalLoja > maiorEstoqueLoja) {
                maiorEstoqueLoja = totalLoja;
                lojaComMaisProdutos = i + 1;
            }
        }

        System.out.println("\n--- Total de Cada Produto Somando Todas as Lojas ---");
        for (int j = 0; j < estoque[0].length; j++) {
            int totalProduto = 0;
            for (int i = 0; i < estoque.length; i++) {
                totalProduto += estoque[i][j];
            }
            System.out.println("Produto " + (j + 1) + " (soma de todas as lojas): " + totalProduto);
        }

        System.out.println("\nA Loja com mais produtos no estoque é a Loja " + lojaComMaisProdutos + " (com " + maiorEstoqueLoja + " unidades no total).");

        scanner.close();
    }
}