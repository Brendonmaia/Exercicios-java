package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio12;

public class Exercicio12Test {
    public static void main(String[] args) {
        Exercicio12 ex = new Exercicio12();
        int num1 = 1;
        int num2 = 2;
        ex.alteraDoisNumeros(num1, num2);
        System.out.println("Fora do método: " + num1 + " e " + num2);
    }
}