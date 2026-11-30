package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio26 {
    protected String nome;

    // Método para definir o nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método para imprimir
    public void imprime() {
        System.out.println("Nome: " + this.nome);
    }
}