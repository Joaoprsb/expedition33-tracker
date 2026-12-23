package com.joaoprsb.expedition33tracker.exceptions;

public class RegiaoEmUsoException extends ConflitoNegocioException{
    public RegiaoEmUsoException(Long id) {
        super("Não é possível excluir a região (ID: %d) porque existem mímicos vinculados a ela.".formatted(id));
    }
}
