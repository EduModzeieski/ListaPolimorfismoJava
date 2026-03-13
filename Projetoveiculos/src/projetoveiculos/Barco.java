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
public class Barco extends Veiculo {

    private String tipo;
    private int capacidade;
    private boolean temMotor;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public boolean isTemMotor() {
        return temMotor;
    }

    public void setTemMotor(boolean temMotor) {
        this.temMotor = temMotor;
    }

    @Override
    public void mover() {
        System.out.println("O barco está navegando 🚤");
    }
}
