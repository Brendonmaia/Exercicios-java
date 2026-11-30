package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];

        System.out.println("--- Digite 10 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("\nDigite um número para contar repetições: ");
        int busca = scanner.nextInt();

        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == busca) {
                contador++;
            }
        }

        System.out.println("O número " + busca + " aparece " + contador + " vezes.");

        scanner.close();
    }
}