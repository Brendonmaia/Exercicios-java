package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio32;

class Desenvolvedor extends Exercicio32 {
    @Override
    public void imprime() {
        System.out.println("Imprimindo Desenvolvedor");
    }
}

public class Exercicio32Test {
    public static void main(String[] args) {
        Desenvolvedor dev = new Desenvolvedor();
        dev.imprime();
    }
}