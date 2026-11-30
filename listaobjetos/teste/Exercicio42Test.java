package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio42;
import java.io.IOException;

public class Exercicio42Test {
    public static void main(String[] args) {
        try {
            Exercicio42.criarArquivo();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}