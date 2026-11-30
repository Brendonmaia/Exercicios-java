package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.FuncionarioHeranca;

public class Exercicio26Test {
    public static void main(String[] args) {
        FuncionarioHeranca f = new FuncionarioHeranca();

        // Usando o método setter em vez de acessar o atributo direto
        f.setNome("Zoro");
        f.salario = 5000;

        f.imprimeSalario();
    }
}