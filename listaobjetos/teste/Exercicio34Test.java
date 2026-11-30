package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio34;

class Imovel implements Exercicio34 {
    @Override
    public void insere() {
        System.out.println("Inserindo imóvel no banco de dados.");
    }
}

public class Exercicio34Test {
    public static void main(String[] args) {
        Imovel imovel = new Imovel();
        imovel.insere();
    }
}