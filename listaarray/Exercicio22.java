package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] array1 = new int[5];
        int[] array2 = new int[5];

        System.out.println("--- Digite 5 números para o primeiro array ---");
        for (int i = 0; i < array1.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            array1[i] = scanner.nextInt();
        }

        System.out.println("\n--- Digite 5 números para o segundo array ---");
        for (int i = 0; i < array2.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            array2[i] = scanner.nextInt();
        }

        boolean iguais = true;
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                iguais = false;
                break;
            }
        }

        if (iguais) {
            System.out.println("\nOs dois arrays são EXATAMENTE iguais!");
        } else {
            System.out.println("\nOs arrays são DIFERENTES.");
        }

        scanner.close();
    }
}