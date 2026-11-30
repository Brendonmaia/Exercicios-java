package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] idades = new int[6];

        System.out.println("--- Digite a idade de 6 pessoas ---");
        for (int i = 0; i < idades.length; i++) {
            System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
            idades[i] = scanner.nextInt();
        }

        System.out.println("\n--- Idades Cadastradas ---");
        for (int i = 0; i < idades.length; i++) {
            System.out.println("Pessoa " + (i + 1) + " tem " + idades[i] + " anos.");
        }

        scanner.close();
    }
}