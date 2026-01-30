package app;

import model.*;
import repository.RepositorioUsuarios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DevTrack {

    public static void main(String[] args) {

        RepositorioUsuarios repo = new RepositorioUsuarios();
        Scanner sc = new Scanner(System.in);

        Desenvolvedor dev = new Desenvolvedor("Alysson", "alysson@email.com");
        dev.setSenha("123456");

        Gerente gerente = new Gerente("Carlos", "carlos@email.com");
        gerente.setSenha("abcdef");

        Tester tester = new Tester("Ana", "ana@email.com");
        tester.setSenha("654321");

        repo.salvarUsuario(dev);
        repo.salvarUsuario(gerente);
        repo.salvarUsuario(tester);

        // Autenticação
        dev.autenticar("123456");

        // Polimorfismo
        List<Usuario> equipe = new ArrayList<>();
        equipe.add(dev);
        equipe.add(gerente);
        equipe.add(tester);

        System.out.println("\n--- Execução de Tarefas ---");
        for (Usuario u : equipe) {
            u.realizarTarefa();
        }

        // Interface
        System.out.println("\n--- Exportação de Relatórios ---");
        gerente.exportarRelatorio();
        tester.exportarRelatorio();

        // Persistência simulada
        repo.listarUsuarios();
    }
}
