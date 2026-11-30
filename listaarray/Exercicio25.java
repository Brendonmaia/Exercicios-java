package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        int somaImpares = 0;

        System.out.println("--- Digite 10 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();

            if (numeros[i] % 2 != 0) {
                somaImpares += numeros[i];
            }
        }

        System.out.println("\nA soma de todos os números ímpares é: " + somaImpares);

        scanner.close();
    }
}