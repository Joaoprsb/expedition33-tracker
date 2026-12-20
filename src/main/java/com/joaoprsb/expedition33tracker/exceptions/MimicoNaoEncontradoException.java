package com.joaoprsb.expedition33tracker.exceptions;

public class MimicoNaoEncontradoException extends RecursoNaoEncontradoException {
    public MimicoNaoEncontradoException(Long id) {
        super("Mímico não encontrado com o ID: " + id);
    }
}