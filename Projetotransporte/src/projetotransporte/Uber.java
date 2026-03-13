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
public class Uber extends Transporte {

    @Override
    public void calcularTarifa() {
        System.out.println("Tarifa do Uber calculada por distância e tempo.");
    }
}