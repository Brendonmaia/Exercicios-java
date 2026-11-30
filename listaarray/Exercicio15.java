package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];

        System.out.println("--- Digite 5 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("\n--- O dobro de cada valor ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] + " x 2 = " + (numeros[i] * 2));
        }

        scanner.close();
    }
}