package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[6];

        System.out.println("--- Digite 6 notas ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double maior = notas[0];
        double menor = notas[0];
        double soma = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
            soma += notas[i];
        }

        double media = soma / notas.length;

        System.out.println("\nMaior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        System.out.println("Média da turma: " + media);

        scanner.close();
    }
}