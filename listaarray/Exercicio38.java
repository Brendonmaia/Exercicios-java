package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[4];
        double[][] notas = new double[4][3];

        System.out.println("--- Cadastro de Alunos e Notas ---");
        for (int i = 0; i < 4; i++) {
            System.out.print("\nNome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
            System.out.println("Digite as 3 notas:");
            for (int j = 0; j < 3; j++) {
                System.out.print("Nota " + (j + 1) + ": ");
                notas[i][j] = scanner.nextDouble();
            }
            scanner.nextLine();
        }

        System.out.println("\n--- Boletim Final ---");
        for (int i = 0; i < 4; i++) {
            double soma = 0;
            System.out.print("Aluno: " + nomes[i] + " | Notas: [");
            for (int j = 0; j < 3; j++) {
                soma += notas[i][j];
                System.out.print(notas[i][j] + (j < 2 ? ", " : ""));
            }
            double media = soma / 3;
            String situacao = (media >= 7.0) ? "Aprovado" : "Reprovado";
            System.out.println("] | Média: " + media + " | Situação: " + situacao);
        }

        scanner.close();
    }
}