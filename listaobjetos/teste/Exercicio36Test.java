package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio35;
import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio36;

class Computer extends Exercicio35 {
    public Computer(String nome) { super(nome); }
}

public class Exercicio36Test {
    public static void main(String[] args) {
        Computer comp = new Computer("MacBook");
        Exercicio36.calculaImposto(comp);
    }
}