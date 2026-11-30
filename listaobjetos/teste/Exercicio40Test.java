package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio40;

public class Exercicio40Test {
    public static void main(String[] args) {
        try {
            Exercicio40.lerDados();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("Fechando recurso de conexão/arquivo obrigatório.");
        }
    }
}