package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio27;

class FuncionarioConstrutor extends Exercicio27 {
    public FuncionarioConstrutor(String nome) {
        super(nome);
        System.out.println("Construtor Funcionário");
    }
}

public class Exercicio27Test {
    public static void main(String[] args) {
        new FuncionarioConstrutor("Luffy");
    }
}