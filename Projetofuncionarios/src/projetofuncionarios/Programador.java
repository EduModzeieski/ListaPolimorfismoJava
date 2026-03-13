
package projetofuncionarios;

public class Programador extends Funcionario {

    private String linguagem;
    private int projetos;
    private boolean remoto;

    public String getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    public int getProjetos() {
        return projetos;
    }

    public void setProjetos(int projetos) {
        this.projetos = projetos;
    }

    public boolean isRemoto() {
        return remoto;
    }

    public void setRemoto(boolean remoto) {
        this.remoto = remoto;
    }

    @Override
    public void trabalhar() {
        System.out.println("O programador está escrevendo código.");
    }
    
}
