/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetosonsdosanimais;

/**
 *
 * @author eduar
 */
public class Leao extends Animal {

    private String habitat;
    private double tamanhoJuba;
    private boolean lider;

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public double getTamanhoJuba() {
        return tamanhoJuba;
    }

    public void setTamanhoJuba(double tamanhoJuba) {
        this.tamanhoJuba = tamanhoJuba;
    }

    public boolean isLider() {
        return lider;
    }

    public void setLider(boolean lider) {
        this.lider = lider;
    }

    @Override
    public void emitirSom() {
        System.out.println("O leão ruge: Rooooar!");
    }
}