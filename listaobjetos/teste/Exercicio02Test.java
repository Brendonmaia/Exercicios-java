package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio02;

public class Exercicio02Test {
    public static void main(String[] args) {
        // Criando o objeto Professor
        Exercicio02 professor = new Exercicio02();

        // Atribuindo os valores
        professor.nome = "Jailson";
        professor.idade = 45;
        professor.sexo = "Masculino";

        // Imprimindo os resultados no console
        System.out.println("Nome do Professor: " + professor.nome);
        System.out.println("Idade: " + professor.idade);
        System.out.println("Sexo: " + professor.sexo);
    }
}