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
public class Metro extends Transporte {

    @Override
    public void calcularTarifa() {
        System.out.println("Tarifa do metrô: R$ 5,00");
    }
}