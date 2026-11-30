package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio09 {
    public void somaArray(int[] numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println("Soma total: " + soma);
    }
}