package com.joaoprsb.expedition33tracker.exceptions;

public abstract class ConflitoNegocioException extends RuntimeException {
    protected ConflitoNegocioException(String mensagem) {
        super(mensagem);
    }
}