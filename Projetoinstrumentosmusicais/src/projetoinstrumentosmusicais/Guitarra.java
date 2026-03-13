
package projetoinstrumentosmusicais;

public class Guitarra extends Instrumento {

    private int cordas;
    private String captador;
    private boolean distorcao;

    public int getCordas() {
        return cordas;
    }

    public void setCordas(int cordas) {
        this.cordas = cordas;
    }

    public String getCaptador() {
        return captador;
    }

    public void setCaptador(String captador) {
        this.captador = captador;
    }

    public boolean isDistorcao() {
        return distorcao;
    }

    public void setDistorcao(boolean distorcao) {
        this.distorcao = distorcao;
    }

    @Override
    public void tocar() {
        System.out.println("A guitarra está tocando: Raaaaa 🎸");
    }
    
}
