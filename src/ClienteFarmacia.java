package padroescomportamentais.templatemethod;

public abstract class ClienteFarmacia {

    private int codigo;
    protected String nome;
    private float valorGastoMensal;
    private float pontosSaude;

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public float getValorGastoMensal() { return valorGastoMensal; }
    public void setValorGastoMensal(float valorGastoMensal) { this.valorGastoMensal = valorGastoMensal; }

    public float getPontosSaude() { return pontosSaude; }
    public void setPontosSaude(float pontosSaude) { this.pontosSaude = pontosSaude; }

    public float calcularScore() {
        return (this.valorGastoMensal + this.pontosSaude) / 2;
    }

    public abstract String verificarCategoria();

    public String getTipo() {
        return "Cliente";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "codigo=" + this.codigo +
                ", nome='" + this.nome + '\'' +
                ", categoria=" + this.verificarCategoria() +
                '}';
    }
}
