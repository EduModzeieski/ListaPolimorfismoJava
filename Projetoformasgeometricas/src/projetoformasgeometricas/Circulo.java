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
public class Circulo extends Forma {

    private double raio;
    private double diametro;
    private String unidade;

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getDiametro() {
        return diametro;
    }

    public void setDiametro(double diametro) {
        this.diametro = diametro;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    @Override
    public double calcularArea() {
        double area = Math.PI * raio * raio;
        System.out.println("Área do círculo: " + area);
        return area;
    }
    
}
