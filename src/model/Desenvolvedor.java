package model;

public class Desenvolvedor extends Usuario {

    public Desenvolvedor(String nome, String email) {
        super(nome, email, "Desenvolvedor");
    }

    @Override
    public void realizarTarefa() {
        System.out.println(nome + " está desenvolvendo funcionalidades.");
    }
}
