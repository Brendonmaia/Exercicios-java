package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[8];

        System.out.println("--- Digite 8 números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("\nDigite um número para buscar: ");
        int busca = scanner.nextInt();

        boolean encontrado = false;
        int posicao = -1;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == busca) {
                encontrado = true;
                posicao = i;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Número encontrado na posição (índice): " + posicao);
        } else {
            System.out.println("O número não existe no array.");
        }

        scanner.close();
    }
}