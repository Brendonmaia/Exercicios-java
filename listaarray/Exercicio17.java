package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8];
        int aprovados = 0;
        int reprovados = 0;

        System.out.println("--- Digite a nota de 8 alunos ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota do aluno " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();

            if (notas[i] >= 7.0) {
                aprovados++;
            } else {
                reprovados++;
            }
        }

        System.out.println("\nTotal de aprovados: " + aprovados);
        System.out.println("Total de reprovados: " + reprovados);

        scanner.close();
    }
}