package model;

public abstract class Usuario {

    protected String nome;
    protected String email;
    protected String cargo;
    private String senha;

    public Usuario(String nome, String email, String cargo) {
        this.nome = nome;
        this.email = email;
        this.cargo = cargo;
    }

    public abstract void realizarTarefa();

    public void setSenha(String senha) {
        if (senha.length() >= 6) {
            this.senha = senha;
        } else {
            System.out.println("Senha deve ter no mínimo 6 caracteres.");
        }
    }

    public boolean autenticar(String senha) {
        if (this.senha != null && this.senha.equals(senha)) {
            System.out.println("Autenticação realizada com sucesso para " + nome);
            return true;
        } else {
            System.out.println("Falha na autenticação para " + nome);
            return false;
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }
}
