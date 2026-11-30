package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio19;

public class Exercicio19Test {
    public static void main(String[] args) {
        Exercicio19.setTaxaJuros(0.1);
        System.out.println("Nova Taxa: " + Exercicio19.getTaxaJuros());
    }
}