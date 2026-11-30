package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio41;

public class Exercicio41Test {
    public static void main(String[] args) {
        try {
            throw new Exercicio41();
        } catch (Exercicio41 e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}