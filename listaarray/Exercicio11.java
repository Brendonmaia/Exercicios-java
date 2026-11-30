package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[5];

        System.out.println("--- Digite o nome de 5 alunos ---");
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        System.out.print("\nDigite um nome para pesquisar: ");
        String busca = scanner.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(busca)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("O nome foi encontrado na lista!");
        } else {
            System.out.println("O nome NÃO foi encontrado na lista.");
        }

        scanner.close();
    }
}