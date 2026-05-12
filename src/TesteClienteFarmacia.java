package padroescomportamentais.templatemethod;

public class TesteClienteFarmacia {

    public static void main(String[] args) {


        ClienteComum clienteComum = new ClienteComum();
        clienteComum.setCodigo(101);
        clienteComum.setNome("Lucas");
        clienteComum.setValorGastoMensal(30.0f);
        clienteComum.setPontosSaude(40.0f);

        System.out.println("TESTE CLIENTE COMUM");
        System.out.println("Nome: " + clienteComum.getNome());
        System.out.println("Score: " + clienteComum.calcularScore());
        System.out.println("Categoria: " + clienteComum.verificarCategoria());
        System.out.println(clienteComum.getInfo());

        System.out.println();


        ClienteFidelidade clienteFidelidade = new ClienteFidelidade();
        clienteFidelidade.setCodigo(202);
        clienteFidelidade.setNome("Fernanda");
        clienteFidelidade.setValorGastoMensal(100.0f);
        clienteFidelidade.setPontosSaude(90.0f);

        System.out.println("ESTE CLIENTE FIDELIDADE");
        System.out.println("Nome: " + clienteFidelidade.getNome());
        System.out.println("Score: " + clienteFidelidade.calcularScore());
        System.out.println("Categoria: " + clienteFidelidade.verificarCategoria());
        System.out.println(clienteFidelidade.getInfo());
    }
}