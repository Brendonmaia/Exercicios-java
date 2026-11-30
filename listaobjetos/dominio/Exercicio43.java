package flamingo.aprendendo.basico.listaobjetos.dominio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Exercicio43 {
    public static void escrever() {
        File file = new File("file.txt");
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write("O Dev Samurai aprendeu Java!\n");
            System.out.println("Escrito com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}