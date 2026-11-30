package flamingo.aprendendo.basico.listaobjetos.dominio;

public class Exercicio19 {
    private String nome;
    private static double taxaJuros = 0.05;

    public static void setTaxaJuros(double taxaJuros) {
        Exercicio19.taxaJuros = taxaJuros;
    }

    public static double getTaxaJuros() {
        return Exercicio19.taxaJuros;
    }
}