package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] vendas = new double[3][4];

        System.out.println("--- Cadastro de Vendas (3 vendedores, 4 vendas cada) ---");
        for (int i = 0; i < vendas.length; i++) {
            System.out.println("\nVendedor " + (i + 1) + ":");
            for (int j = 0; j < vendas[i].length; j++) {
                System.out.print("Valor da venda " + (j + 1) + ": ");
                vendas[i][j] = scanner.nextDouble();
            }
        }

        double maiorTotal = -1;
        int melhorVendedor = -1;

        System.out.println("\n--- Total Vendido por Vendedor ---");
        for (int i = 0; i < vendas.length; i++) {
            double totalVendedor = 0;
            for (int j = 0; j < vendas[i].length; j++) {
                totalVendedor += vendas[i][j];
            }
            System.out.println("Vendedor " + (i + 1) + " - Total: R$ " + totalVendedor);

            if (totalVendedor > maiorTotal) {
                maiorTotal = totalVendedor;
                melhorVendedor = i + 1;
            }
        }

        System.out.println("\nO Vendedor que vendeu mais foi o Vendedor " + melhorVendedor + " com um total de R$ " + maiorTotal + "!");

        scanner.close();
    }
}