package repository;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class RepositorioUsuarios {

    private List<Usuario> usuarios = new ArrayList<>();

    public void salvarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarUsuarios() {
        System.out.println("\n--- Usuários Cadastrados ---");
        for (Usuario u : usuarios) {
            System.out.println(u.getNome() + " - " + u.getCargo());
        }
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}
