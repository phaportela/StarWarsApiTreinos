package br.java.alura.starwars;

public class PersonagemNaoEncontradoException extends RuntimeException {
    public PersonagemNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
