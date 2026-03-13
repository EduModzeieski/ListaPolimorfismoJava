/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetoveiculos;

/**
 *
 * @author eduar
 */
public class Projetoveiculos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Veiculo v1 = new Carro();
        Veiculo v2 = new Moto();
        Veiculo v3 = new Bicicleta();
        Veiculo v4 = new Aviao();
        Veiculo v5 = new Barco();

        v1.mover();
        v2.mover();
        v3.mover();
        v4.mover();
        v5.mover();

    }
}