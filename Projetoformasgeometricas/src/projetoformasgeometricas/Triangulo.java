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
public class Triangulo extends Forma {

    private double base;
    private double altura;
    private String unidade;

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    @Override
    public double calcularArea() {
        double area = (base * altura) / 2;
        System.out.println("Área do triângulo: " + area);
        return area;
    }
    
}
