package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio29;

class FuncionarioSuper extends Exercicio29 {
    @Override
    public void calculaImposto() {
        super.calculaImposto();
        System.out.println("Calculando imposto do funcionário");
    }
}

public class Exercicio29Test {
    public static void main(String[] args) {
        FuncionarioSuper f = new FuncionarioSuper();
        f.calculaImposto();
    }
}