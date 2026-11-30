package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio17 {
    public String nome;
    public int[] episodios;

    {
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i + 1;
        }
    }

    public Exercicio17(String nome) {
        this.nome = nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }
}