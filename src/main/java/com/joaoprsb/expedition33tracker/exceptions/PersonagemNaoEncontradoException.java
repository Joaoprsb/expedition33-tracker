package com.joaoprsb.expedition33tracker.exceptions;

public class PersonagemNaoEncontradoException extends RecursoNaoEncontradoException {
    public PersonagemNaoEncontradoException(Long id) {
        super("Personagem não encontrado com o ID: " + id);
    }

    public PersonagemNaoEncontradoException(String slug) {
        super("Personagem não encontrado com o slug: " + slug);
    }
}
