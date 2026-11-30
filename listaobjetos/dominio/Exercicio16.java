package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio16 {
    public String nome;
    public String tipo;
    public int episodios;

    public Exercicio16(String nome, String tipo, int episodios) {
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
    }

    public Exercicio16(String nome, String tipo, int episodios, String genero) {
        this(nome, tipo, episodios);
        System.out.println("Gênero: " + genero);
    }

    public void imprime() {
        System.out.println(this.nome + " | " + this.tipo + " | " + this.episodios);
    }
}