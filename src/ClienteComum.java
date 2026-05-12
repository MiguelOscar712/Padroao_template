package padroescomportamentais.templatemethod;

public class ClienteComum extends ClienteFarmacia {

    public String verificarCategoria() {
        if (this.calcularScore() >= 50.0f) {
            return "Prata";
        } else {
            return "Bronze";
        }
    }
}

