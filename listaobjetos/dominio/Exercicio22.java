package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio22 {
    private String nome;
    private Exercicio21 equipe;

    public Exercicio22(String nome) {
        this.nome = nome;
    }

    public void imprime() {
        System.out.println(this.nome);
        if (this.equipe != null) {
            System.out.println(this.equipe.nome);
        }
    }

    public void setEquipe(Exercicio21 equipe) {
        this.equipe = equipe;
    }
}