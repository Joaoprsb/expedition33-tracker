package com.joaoprsb.expedition33tracker.exceptions;

public class RegiaoDuplicadaException extends ConflitoNegocioException{
    public RegiaoDuplicadaException(String nome) {
        super("Já existe uma região cadastrada com o nome '%s'.".formatted(nome));
    }
}
