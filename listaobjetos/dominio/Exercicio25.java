package flamingo.aprendendo.basico.listaobjetos.dominio;

import java.util.Scanner;

public class Exercicio25 {
    public void lerDados() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite seu nome:");
        String nome = entrada.nextLine();
        System.out.println("Nome digitado: " + nome);
    }
}