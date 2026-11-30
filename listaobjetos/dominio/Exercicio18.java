package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio18 {
    public String nome;
    public static String escola = "Academia Ninja";

    public Exercicio18(String nome) {
        this.nome = nome;
    }

    public void imprime() {
        System.out.println("Nome: " + this.nome + " | Escola: " + Exercicio18.escola);
    }
}