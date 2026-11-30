package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio03;

public class Exercicio03Test {
    public static void main(String[] args) {
        Exercicio03 carro = new Exercicio03();
        carro.nome = "Fusca";
        carro.modelo = "Itamar";
        carro.ano = 1996;

        System.out.println("Carro: " + carro.nome + " | Modelo: " + carro.modelo + " | Ano: " + carro.ano);
    }
}