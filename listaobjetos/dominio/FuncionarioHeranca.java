package flamingo.aprendendo.basico.listaobjetos.dominio;

public class FuncionarioHeranca extends Exercicio26 {
    public double salario;

    public void imprimeSalario() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Salário: " + this.salario);
    }
}