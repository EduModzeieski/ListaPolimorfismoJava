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
public class CartaoCredito extends Pagamentos {

    private String numeroCartao;
    private String titular;
    private String bandeira;

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com cartão de crédito.");
    }
}
