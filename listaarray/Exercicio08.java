package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        int impares = 0;

        System.out.println("--- Digite 10 números inteiros ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                impares++;
            }
        }

        System.out.println("\nQuantidade de números ímpares: " + impares);

        scanner.close();
    }
}