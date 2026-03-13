
package projetofuncionarios;

public class Vendedor extends Funcionario {

    private double comissao;
    private int vendas;
    private String regiao;

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    public int getVendas() {
        return vendas;
    }

    public void setVendas(int vendas) {
        this.vendas = vendas;
    }

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

    @Override
    public void trabalhar() {
        System.out.println("O vendedor está atendendo clientes e realizando vendas.");
    }
    
}
