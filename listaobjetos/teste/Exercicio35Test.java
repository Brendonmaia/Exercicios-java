package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio35;

class Tomate extends Exercicio35 {
    public Tomate(String nome) { super(nome); }
}

public class Exercicio35Test {
    public static void main(String[] args) {
        Exercicio35 produto = new Tomate("Tomate Siciliano");
        System.out.println(produto.getNome());
    }
}