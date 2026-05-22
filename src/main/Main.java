package main;

import exceptions.LivroIndisponivelException;
import model.Aluno;
import model.Livro;
import model.Professor;
import service.ServiceBiblioteca;

public class Main {
    public static void main(String[] args) {
        ServiceBiblioteca biblioteca = new ServiceBiblioteca();

        // Teste para Adicionar livros
        biblioteca.adicionarLivro(new Livro("Clean Code", "Robert C. Martin", true));
        biblioteca.adicionarLivro(new Livro("Java: Como Programar", "Deitel", true));
        biblioteca.adicionarLivro(new Livro("Design Patterns", "Gang of Four", true));


        // Criando usuários
        Aluno aluno = new Aluno("Fábio Enzo", "fenzo@email.com");
        Professor professor = new Professor("Dra. Ana Lima", "ana@email.com");

        System.out.println("Sistema de Biblioteca");
        System.out.println("Usuários: " + aluno + " | " + professor);

        // Listar disponíveis
        biblioteca.listarLivrosDisponiveis();

        // Empréstimo bem-sucedido
        try {
            biblioteca.emprestarLivro("Clean Code", aluno);
        } catch (LivroIndisponivelException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Tentativa de empréstimo do mesmo livro (lança exceção)
        try {
            biblioteca.emprestarLivro("Clean Code", professor);
        } catch (LivroIndisponivelException e) {
            System.out.println("\n✘ Erro: " + e.getMessage());
        }

        // Listar após empréstimo
        biblioteca.listarLivrosDisponiveis();

        // Devolução
        biblioteca.devolverLivro("Clean Code");
        biblioteca.listarLivrosDisponiveis();
    }
}
