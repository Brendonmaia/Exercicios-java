package flamingo.aprendendo.basico.listaarray;

import java.util.Scanner; // 1. Importa a ferramenta para ler o teclado
public class Exercicio01 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in); // 2. Cria o leitor chamado scanner

            String[] nomes = new String[5]; // 3. Cria a gaveta (array) para 5 nomes

            // --- PARTE A: Preenchendo a gaveta com o Scanner ---
            for (int i = 0; i < nomes.length; i++) {
                System.out.println("Digite o nome do aluno " + (i + 1) + ": ");
                nomes[i] = scanner.nextLine(); // Salva o que você digitar na posição "i"
            }

            // --- PARTE B: Mostrando os nomes que foram guardados ---
            System.out.println("\n--- Alunos Cadastrados ---");
            for (int i = 0; i < nomes.length; i++) {
                System.out.println("Aluno na posição " + i + ": " + nomes[i]);
            }

            scanner.close(); // Fecha o leitor para liberar memória
        }
    }

