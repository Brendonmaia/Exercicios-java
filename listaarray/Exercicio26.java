package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner;

public class Exercicio26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[6];

        System.out.println("--- Digite 6 nomes ---");
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        System.out.println("\n--- Nomes com mais de 5 letras ---");
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].length() > 5) {
                System.out.println(nomes[i] + " (" + nomes[i].length() + " letras)");
            }
        }

        scanner.close();
    }
}