package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio20 {
    private String nome;
    private static int[] episodios;

    {
        // Bloco de inicialização de instância
    }

    static {
        episodios = new int[10];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i + 1;
        }
    }

    public Exercicio20() {
        for (int episodio : Exercicio20.episodios) {
            System.out.print(episodio + " ");
        }
    }
}