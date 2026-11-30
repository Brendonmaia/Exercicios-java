package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio10 {
    public void somaVarargs(int... numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println("Soma Varargs: " + soma);
    }
}