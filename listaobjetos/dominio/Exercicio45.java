package flamingo.aprendendo.basico.listaobjetos.dominio;

import java.io.*;

public class Exercicio45 {
    public static void escreverELe() {
        File file = new File("buffer.txt");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file));
             BufferedReader br = new BufferedReader(new FileReader(file))) {
            bw.write("Testando BufferedWriter no Java.");
            bw.newLine();
            bw.flush();

            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println("Lido: " + linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}