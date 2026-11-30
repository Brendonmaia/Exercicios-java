package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio38;
import java.io.IOException;

public class Exercicio38Test {
    public static void main(String[] args) {
        try {
            Exercicio38.criarNovoArquivo();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}