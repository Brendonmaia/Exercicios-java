package flamingo.aprendendo.basico.listaobjetos.dominio;

import java.io.File;
import java.io.IOException;

public class Exercicio42 {
    public static void criarArquivo() throws IOException {
        File file = new File("teste.txt");
        boolean isCriado = file.createNewFile();
        System.out.println("Arquivo criado? " + isCriado);
    }
}