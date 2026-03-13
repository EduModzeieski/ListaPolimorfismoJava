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
public class Vaca extends Animal {

    private String raca;
    private double producaoLeite;
    private String cor;

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public double getProducaoLeite() {
        return producaoLeite;
    }

    public void setProducaoLeite(double producaoLeite) {
        this.producaoLeite = producaoLeite;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public void emitirSom() {
        System.out.println("A vaca faz: Muuuu!");
    }
}