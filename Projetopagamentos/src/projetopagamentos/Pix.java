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
public class Pix extends Pagamentos {

    private String chavePix;
    private String banco;
    private String tipoChave;

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getTipoChave() {
        return tipoChave;
    }

    public void setTipoChave(String tipoChave) {
        this.tipoChave = tipoChave;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado via PIX.");
    }
    
}
