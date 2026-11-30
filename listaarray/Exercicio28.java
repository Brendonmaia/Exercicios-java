package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[5];
        double[] notas = new double[5];

        System.out.println("--- Cadastro de Alunos e Notas ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Nome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
            System.out.print("Nota do aluno " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            scanner.nextLine();
        }

        System.out.println("\n--- Relatório Final ---");
        for (int i = 0; i < 5; i++) {
            String situacao = (notas[i] >= 7.0) ? "Aprovado" : "Reprovado";
            System.out.println("Aluno: " + nomes[i] + " | Nota: " + notas[i] + " | Situação: " + situacao);
        }

        scanner.close();
    }
}