
package projetoinstrumentosmusicais;

public class Violao extends Instrumento {

    private int cordas;
    private String material;
    private boolean eletrico;

    public int getCordas() {
        return cordas;
    }

    public void setCordas(int cordas) {
        this.cordas = cordas;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public boolean isEletrico() {
        return eletrico;
    }

    public void setEletrico(boolean eletrico) {
        this.eletrico = eletrico;
    }

    @Override
    public void tocar() {
        System.out.println("O violão está tocando: Plim Plim 🎸");
    }
    
}
