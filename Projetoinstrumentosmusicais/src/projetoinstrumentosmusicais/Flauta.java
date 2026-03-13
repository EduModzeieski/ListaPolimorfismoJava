
package projetoinstrumentosmusicais;

public class Flauta extends Instrumento {

    private String material;
    private boolean transversal;
    private int tamanho;

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public boolean isTransversal() {
        return transversal;
    }

    public void setTransversal(boolean transversal) {
        this.transversal = transversal;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public void tocar() {
        System.out.println("A flauta está tocando: Fiiii 🎶");
    }
    
}
