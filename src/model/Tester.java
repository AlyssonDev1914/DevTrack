package model;

public class Tester extends Usuario implements Exportavel {

    public Tester(String nome, String email) {
        super(nome, email, "Tester");
    }

    @Override
    public void realizarTarefa() {
        System.out.println(nome + " está testando o sistema.");
    }

    @Override
    public void exportarRelatorio() {
        System.out.println("Relatório de testes exportado.");
    }
}
