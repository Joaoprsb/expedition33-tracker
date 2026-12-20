package com.joaoprsb.expedition33tracker.exceptions;

public class MimicoDuplicadoException extends ConflitoNegocioException {
    public MimicoDuplicadoException(String nome, String regiao) {
        super("Já existe um mímico chamado '%s' na região '%s'.".formatted(nome, regiao));
    }
}