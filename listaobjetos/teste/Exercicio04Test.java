package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio04;

public class Exercicio04Test {
    public static void main(String[] args) {
        Exercicio04 funcionario = new Exercicio04();
        funcionario.nome = "Sanji";
        funcionario.idade = 21;
        funcionario.salarios = new double[]{1200.50, 1500.00, 1800.30};

        System.out.println("Funcionário: " + funcionario.nome);
        double soma = 0;
        for (double salario : funcionario.salarios) {
            soma += salario;
        }
        System.out.println("Média salarial: " + (soma / funcionario.salarios.length));
    }
}