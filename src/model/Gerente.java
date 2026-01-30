package model;

public class Gerente extends Usuario implements Exportavel {

    public Gerente(String nome, String email) {
        super(nome, email, "Gerente");
    }

    @Override
    public void realizarTarefa() {
        System.out.println(nome + " está gerenciando o projeto.");
    }

    @Override
    public void exportarRelatorio() {
        System.out.println("Relatório gerencial exportado.");
    }
}
