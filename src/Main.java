// FICHEIRO: Main.java
// so para ver se as classes nascem. ainda nao ha menu.

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana Santos", "912345678");
        Peca peca = new Peca("Ecra telemovel", 35.0, 4);
        Reparacao reparacao = new Reparacao("Samsung A12, ecra partido", cliente.getNome());

        System.out.println(cliente);
        System.out.println(peca);
        System.out.println(reparacao);

        peca.baixar(1);
        reparacao.setEstado("em reparacao");

        System.out.println(peca);
        System.out.println(reparacao);
    }
}
