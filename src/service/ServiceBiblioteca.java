package service;

import exceptions.LivroIndisponivelException;
import model.Livro;
import model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class ServiceBiblioteca {
    private List<Livro> livros = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivrosDisponiveis() {
        System.out.println("\n Livros Disponíveis");
        boolean encontrou = false;
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(" - " + livro);
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum livro disponível");
    }

    public void emprestarLivro(String titulo, Usuario usuario) throws LivroIndisponivelException {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (!livro.isDisponivel()) {
                    throw new LivroIndisponivelException(titulo);
                }
                livro.setDisponivel(false);
                System.out.println("\n✔ Empréstimo realizado: \"" + titulo + "\" para " + usuario.getNome());
                return;
            }
        }
        System.out.println("\n✘ Livro \"" + titulo + "\" não encontrado no acervo.");
    }

    public void devolverLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                livro.setDisponivel(true);
                System.out.println("\n✔ Livro \"" + titulo + "\" devolvido.");
                return;
            }
        }
        System.out.println("\n✘ Livro \"" + titulo + "\" não encontrado.");
    }
}