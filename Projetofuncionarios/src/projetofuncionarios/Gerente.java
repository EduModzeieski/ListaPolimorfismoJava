package projetofuncionarios;

public class Gerente extends Funcionario {

    private int equipe;
    private String nivel;
    private boolean bonus;

    public int getEquipe() {
        return equipe;
    }

    public void setEquipe(int equipe) {
        this.equipe = equipe;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public boolean isBonus() {
        return bonus;
    }

    public void setBonus(boolean bonus) {
        this.bonus = bonus;
    }

    @Override
    public void trabalhar() {
        System.out.println("O gerente está coordenando a equipe.");
    }

    
}
