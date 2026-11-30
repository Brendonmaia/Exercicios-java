package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];
        int[] dobros = new int[5];

        System.out.println("--- Digite 5 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            dobros[i] = numeros[i] * 2;
        }

        System.out.println("\n--- Segundo array com os valores dobrados ---");
        for (int i = 0; i < dobros.length; i++) {
            System.out.println("Dobro da posição " + i + ": " + dobros[i]);
        }

        scanner.close();
    }
}