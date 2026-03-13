/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetotransporte;

/**
 *
 * @author eduar
 */
public class Projetotransporte {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Onibus onibus = new Onibus();
        onibus.setNome("Ônibus Urbano");
        onibus.setCapacidade(40);
        onibus.setEmpresa("Transporte Municipal");
        onibus.calcularTarifa();

        Metro metro = new Metro();
        metro.setNome("Metrô Linha Azul");
        metro.setCapacidade(200);
        metro.setEmpresa("Metro Brasil");
        metro.calcularTarifa();

        Uber uber = new Uber();
        uber.setNome("UberX");
        uber.setCapacidade(4);
        uber.setEmpresa("Uber");
        uber.calcularTarifa();
    }
}
