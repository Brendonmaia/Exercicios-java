package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] produtos = new String[5];
        int[] quantidades = new int[5];

        System.out.println("--- Cadastro de Estoque ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Nome do produto " + (i + 1) + ": ");
            produtos[i] = scanner.nextLine();
            System.out.print("Quantidade em estoque do produto " + (i + 1) + ": ");
            quantidades[i] = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("\n--- Produtos com Estoque Abaixo de 5 Unidades ---");
        boolean alerta = false;
        for (int i = 0; i < 5; i++) {
            if (quantidades[i] < 5) {
                System.out.println("Produto: " + produtos[i] + " | Quantidade: " + quantidades[i]);
                alerta = true;
            }
        }

        if (!alerta) {
            System.out.println("Nenhum produto com estoque crítico.");
        }

        scanner.close();
    }
}