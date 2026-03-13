
package projetofuncionarios;

public class SuporteTecnico extends Funcionario {

    private int chamados;
    private String nivel;
    private boolean plantao;

    public int getChamados() {
        return chamados;
    }

    public void setChamados(int chamados) {
        this.chamados = chamados;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public boolean isPlantao() {
        return plantao;
    }

    public void setPlantao(boolean plantao) {
        this.plantao = plantao;
    }

    @Override
    public void trabalhar() {
        System.out.println("O suporte técnico está resolvendo problemas dos usuários.");
    }
    
}
