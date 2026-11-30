package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio05;

public class Exercicio05Test {
    public static void main(String[] args) {
        Exercicio05 estudante = new Exercicio05();
        estudante.nome = "Midoriya";
        estudante.idade = 16;
        estudante.sexo = 'M';
        estudante.imprime();
    }
}