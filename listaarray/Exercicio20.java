package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[6];

        System.out.println("--- Digite 6 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        boolean temRepetido = false;
        for (int i = 0; i < numeros.length; i++) {
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[i] == numeros[j]) {
                    temRepetido = true;
                    break;
                }
            }
            if (temRepetido) {
                break;
            }
        }

        if (temRepetido) {
            System.out.println("\nExiste pelo menos um número repetido!");
        } else {
            System.out.println("\nNão há números repetidos.");
        }

        scanner.close();
    }
}