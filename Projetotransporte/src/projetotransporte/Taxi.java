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
public class Taxi extends Transporte {

    @Override
    public void calcularTarifa() {
        System.out.println("Tarifa do táxi calculada pelo taxímetro.");
    }
}