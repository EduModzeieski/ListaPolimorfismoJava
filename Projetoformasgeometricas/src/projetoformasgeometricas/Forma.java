/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetoformasgeometricas;

/**
 *
 * @author eduar
 */
public class Forma {
    private String cor;
    private String nome;
    private double dimensaoPrincipal;

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getDimensaoPrincipal() {
        return dimensaoPrincipal;
    }

    public void setDimensaoPrincipal(double dimensaoPrincipal) {
        this.dimensaoPrincipal = dimensaoPrincipal;
    }

    public double calcularArea() {
        System.out.println("Área da forma não definida.");
        return 0;
    }
}
