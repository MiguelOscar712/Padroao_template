package padroescomportamentais.templatemethod;

public class Main {

    public static void main(String[] args) {


        ClienteComum cliente1 = new ClienteComum();
        cliente1.setCodigo(1);
        cliente1.setNome("Carlos");
        cliente1.setValorGastoMensal(40.0f);
        cliente1.setPontosSaude(50.0f);


        ClienteFidelidade cliente2 = new ClienteFidelidade();
        cliente2.setCodigo(2);
        cliente2.setNome("Mariana");
        cliente2.setValorGastoMensal(90.0f);
        cliente2.setPontosSaude(80.0f);


        System.out.println("CLIENTE COMUM");
        System.out.println(cliente1.getInfo());
        System.out.println("Score: " + cliente1.calcularScore());

        System.out.println();

        System.out.println("CLIENTE FIDELIDADE");
        System.out.println(cliente2.getInfo());
        System.out.println("Score: " + cliente2.calcularScore());
    }
}