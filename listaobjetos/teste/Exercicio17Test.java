package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio17;

public class Exercicio17Test {
    public static void main(String[] args) {
        Exercicio17 ex = new Exercicio17("Bleach");
        for (int episodio : ex.getEpisodios()) {
            System.out.print(episodio + " ");
        }
    }
}