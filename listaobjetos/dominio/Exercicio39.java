package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio39 {
    public static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Argumento ilegal: divisão por zero.");
        }
        return a / b;
    }
}