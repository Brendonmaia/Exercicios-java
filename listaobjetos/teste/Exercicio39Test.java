package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio39;

public class Exercicio39Test {
    public static void main(String[] args) {
        try {
            System.out.println(Exercicio39.divide(10, 0));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}