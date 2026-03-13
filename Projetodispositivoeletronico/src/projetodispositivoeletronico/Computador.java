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
public class Computador extends Dispositivo {

    @Override
    public void ligar() {
        System.out.println("O computador está iniciando...");
    }
}