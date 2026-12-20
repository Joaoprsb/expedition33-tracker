package com.joaoprsb.expedition33tracker.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.OffsetDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResposta(
        OffsetDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        List<ErroCampo> campos
) {
    public record ErroCampo(String campo, String mensagem) {
    }
}
