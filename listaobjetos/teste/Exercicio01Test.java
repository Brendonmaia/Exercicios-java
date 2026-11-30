package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio01;

public class Exercicio01Test {
    public static void main(String[] args) {
        Exercicio01 estudante = new Exercicio01();

        estudante.nome = "Luffy";
        estudante.idade = 19;
        estudante.sexo = 'M';

        System.out.println("Nome: " + estudante.nome);
        System.out.println("Idade: " + estudante.idade);
        System.out.println("Sexo: " + estudante.sexo);
    }
}