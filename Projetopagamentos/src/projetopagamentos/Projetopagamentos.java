/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetopagamentos;

/**
 *
 * @author eduar
 */
public class Projetopagamentos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Pagamentos p1 = new CartaoCredito();
        Pagamentos p2 = new Pix();
        Pagamentos p3 = new Dinheiro();
        Pagamentos p4 = new Boleto();
        Pagamentos p5 = new TransferenciaBancaria();

        p1.processarPagamento();
        p2.processarPagamento();
        p3.processarPagamento();
        p4.processarPagamento();
        p5.processarPagamento();

    }
}
