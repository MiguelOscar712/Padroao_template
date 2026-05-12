
package padroescomportamentais.templatemethod;

public class ClienteFidelidade extends ClienteFarmacia {

    public String verificarCategoria() {
        if (this.calcularScore() >= 80.0f) {
            return "Ouro";
        } else {
            return "Prata";
        }
    }

    @Override
    public String getTipo() {
        return "ClienteFidelidade";
    }
}
