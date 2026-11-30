package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];

        System.out.println("--- Digite 5 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("\nDigite o número multiplicador: ");
        int multiplicador = scanner.nextInt();

        System.out.println("\n--- Valores multiplicados ---");
        for (int i = 0; i < numeros.length; i++) {
            int resultado = numeros[i] * multiplicador;
            System.out.println(numeros[i] + " x " + multiplicador + " = " + resultado);
        }

        scanner.close();
    }
}