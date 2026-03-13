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
public class Quadrado extends Forma {

    private double lado;
    private String unidade;
    private boolean preenchido;

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public boolean isPreenchido() {
        return preenchido;
    }

    public void setPreenchido(boolean preenchido) {
        this.preenchido = preenchido;
    }

    @Override
    public double calcularArea() {
        double area = lado * lado;
        System.out.println("Área do quadrado: " + area);
        return area;
    }
    
}
