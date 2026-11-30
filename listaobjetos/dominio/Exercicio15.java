package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio15 {
    public String nome;
    public int idade;

    public Exercicio15(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
    }
}