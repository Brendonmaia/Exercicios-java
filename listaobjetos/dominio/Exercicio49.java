package flamingo.aprendendo.basico.listaobjetos.dominio;

import java.util.Calendar;

public class Exercicio49 {
    public static void verCalendario() {
        Calendar c = Calendar.getInstance();
        System.out.println("Ano atual: " + c.get(Calendar.YEAR));
    }
}