package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio08;

public class Exercicio08Test {
    public static void main(String[] args) {
        Exercicio08 calc = new Exercicio08();
        double resultado = calc.divideDoisNumeros(20, 4);
        System.out.println("Resultado da divisão: " + resultado);
    }
}