package com.joaoprsb.expedition33tracker.exceptions;

public class RegiaoNaoEncontradaException extends RecursoNaoEncontradoException{
    public RegiaoNaoEncontradaException(Long id) {
        super("Região não encontrada com o ID: " + id);
    }
}
