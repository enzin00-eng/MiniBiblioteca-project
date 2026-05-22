package exceptions;

public class LivroIndisponivelException extends Exception {

    public LivroIndisponivelException(String tituloLivro) {
        super("O livro \"" + tituloLivro + "\" não está disponível para empréstimo.");
    }
}