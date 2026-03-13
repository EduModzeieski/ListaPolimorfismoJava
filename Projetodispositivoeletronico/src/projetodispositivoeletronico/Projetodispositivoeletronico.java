/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetodispositivoeletronico;

/**
 *
 * @author eduar
 */
public class Projetodispositivoeletronico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Televisao tv = new Televisao();
        tv.setMarca("Samsung");
        tv.setModelo("QLED");
        tv.setConsumoEnergia(120);
        tv.ligar();

        Computador pc = new Computador();
        pc.setMarca("Dell");
        pc.setModelo("Inspiron");
        pc.setConsumoEnergia(300);
        pc.ligar();

        Smartphone celular = new Smartphone();
        celular.setMarca("Apple");
        celular.setModelo("iPhone");
        celular.setConsumoEnergia(15);
        celular.ligar();
    }
}
