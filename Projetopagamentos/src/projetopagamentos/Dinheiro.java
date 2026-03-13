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
public class Dinheiro extends Pagamentos {

    private double valorRecebido;
    private double troco;
    private String moeda;

    public double getValorRecebido() {
        return valorRecebido;
    }

    public void setValorRecebido(double valorRecebido) {
        this.valorRecebido = valorRecebido;
    }

    public double getTroco() {
        return troco;
    }

    public void setTroco(double troco) {
        this.troco = troco;
    }

    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado em dinheiro.");
    }
    
}
