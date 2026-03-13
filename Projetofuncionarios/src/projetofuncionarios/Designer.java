package projetofuncionarios;

public class Designer extends Funcionario {

    private String ferramenta;
    private int projetos;
    private String especialidade;

    public String getFerramenta() {
        return ferramenta;
    }

    public void setFerramenta(String ferramenta) {
        this.ferramenta = ferramenta;
    }

    public int getProjetos() {
        return projetos;
    }

    public void setProjetos(int projetos) {
        this.projetos = projetos;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void trabalhar() {
        System.out.println("O designer está criando artes e layouts.");
    }
    
}
