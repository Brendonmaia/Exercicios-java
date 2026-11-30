package flamingo.aprendendo.basico.listaobjetos.teste;

import flamingo.aprendendo.basico.listaobjetos.dominio.Exercicio37;

class CarroCast extends Exercicio37 {
    public boolean isLuxo;
}

public class Exercicio37Test {
    public static void main(String[] args) {
        Exercicio37 obj = new CarroCast();
        if (obj instanceof CarroCast) {
            CarroCast carro = (CarroCast) obj;
            carro.isLuxo = true;
            System.out.println("É carro de luxo? " + carro.isLuxo);
        }
    }
}