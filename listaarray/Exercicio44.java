package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        System.out.println("--- Digite os valores da matriz 3x3 ---");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.print("\nDigite um número para pesquisar: ");
        int busca = scanner.nextInt();

        boolean encontrado = false;
        int linhaEncontrada = -1;
        int colunaEncontrada = -1;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == busca) {
                    encontrado = true;
                    linhaEncontrada = i;
                    colunaEncontrada = j;
                    break;
                }
            }
            if (encontrado) {
                break;
            }
        }

        if (encontrado) {
            System.out.println("\nNúmero encontrado na linha " + linhaEncontrada + " e coluna " + colunaEncontrada + "!");
        } else {
            System.out.println("\nO número não foi encontrado na matriz.");
        }

        scanner.close();
    }
}