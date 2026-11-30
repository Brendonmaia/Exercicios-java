package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio13;

public class Exercicio13Test {
    public static void main(String[] args) {
        Exercicio13 func = new Exercicio13();
        func.nome = "Zoro";
        func.idade = 21;
        func.salarios = new double[]{5000, 6000, 7000};
        func.imprime();
        func.imprimeMediaSalarial();
    }
}