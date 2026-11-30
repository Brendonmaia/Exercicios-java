package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio33;

class Gerente extends Exercicio33 {
    @Override
    public void calculaBonus() {
        System.out.println("Bônus do gerente calculado.");
    }
}

public class Exercicio33Test {
    public static void main(String[] args) {
        Gerente g = new Gerente();
        g.calculaBonus();
    }
}