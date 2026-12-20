package com.joaoprsb.expedition33tracker.dtos;

import com.joaoprsb.expedition33tracker.entities.Mimico;

public record MimicoResponseDto(
        Long id,
        String nome,
        String regiao,
        boolean coletado,
        String anotacoes
) {
    public static MimicoResponseDto de(Mimico mimico) {
        return new MimicoResponseDto(
                mimico.getId(),
                mimico.getNome(),
                mimico.getRegiao(),
                mimico.isColetado(),
                mimico.getAnotacoes()
        );
    }
}
