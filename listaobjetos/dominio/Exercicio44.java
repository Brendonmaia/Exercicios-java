package flamingo.aprendendo.basico.listaobjetos.dominio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Exercicio44 {
    public static void ler() {
        File file = new File("file.txt");
        try (FileReader fr = new FileReader(file)) {
            int i;
            while ((i = fr.read()) != -1) {
                System.out.print((char) i);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}