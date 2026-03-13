package projetofuncionarios;

public class Projetofuncionarios {

    public static void main(String[] args) {
        Funcionario f1 = new Gerente();
        Funcionario f2 = new Vendedor();
        Funcionario f3 = new Programador();
        Funcionario f4 = new Designer();
        Funcionario f5 = new SuporteTecnico();

        f1.trabalhar();
        f2.trabalhar();
        f3.trabalhar();
        f4.trabalhar();
        f5.trabalhar();

    }
}
