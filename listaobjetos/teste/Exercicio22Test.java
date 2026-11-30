package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio21;
import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio22;

public class Exercicio22Test {
    public static void main(String[] args) {
        Exercicio22 jogador = new Exercicio22("Cafu");
        Exercicio21 selecao = new Exercicio21();
        selecao.nome = "Seleção Brasileira";
        jogador.setEquipe(selecao);
        jogador.imprime();
    }
}