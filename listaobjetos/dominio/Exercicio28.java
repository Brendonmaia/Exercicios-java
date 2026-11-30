package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio28 {
    private String nome;

    public Exercicio28(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Anime: " + this.nome;
    }
}