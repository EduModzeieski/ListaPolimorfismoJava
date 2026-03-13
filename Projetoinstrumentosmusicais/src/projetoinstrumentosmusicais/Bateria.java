
package projetoinstrumentosmusicais;


public class Bateria extends Instrumento {

    private int tambores;
    private boolean eletrica;
    private String material;

    public int getTambores() {
        return tambores;
    }

    public void setTambores(int tambores) {
        this.tambores = tambores;
    }

    public boolean isEletrica() {
        return eletrica;
    }

    public void setEletrica(boolean eletrica) {
        this.eletrica = eletrica;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public void tocar() {
        System.out.println("A bateria está tocando: Tum Tum 🥁");
    }
    
}
