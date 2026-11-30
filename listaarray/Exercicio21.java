package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] soma = new int[5];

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

        for (int i = 0; i < soma.length; i++) {
            soma[i] = array1[i] + array2[i];
        }

        System.out.println("\n--- Array resultante da soma ---");
        for (int i = 0; i < soma.length; i++) {
            System.out.println("Posição " + i + ": " + array1[i] + " + " + array2[i] + " = " + soma[i]);
        }

        scanner.close();
    }
}