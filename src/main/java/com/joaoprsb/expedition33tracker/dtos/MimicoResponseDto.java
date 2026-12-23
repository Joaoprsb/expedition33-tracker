package com.joaoprsb.expedition33tracker.dtos;

import com.joaoprsb.expedition33tracker.entities.Mimico;
import com.joaoprsb.expedition33tracker.entities.Regiao;
import com.joaoprsb.expedition33tracker.enums.Ato;

public record MimicoResponseDto(
        Long id,
        String nome,
        RegiaoResumo regiao,
        String pontoDeReferencia,
        String comoChegar,
        String recompensa
) {

    public record RegiaoResumo(Long id, String nome, Ato ato){}

    public static MimicoResponseDto de(Mimico mimico) {
        Regiao regiao = mimico.getRegiao();
        return new MimicoResponseDto(
                mimico.getId(),
                mimico.getNome(),
                new RegiaoResumo(regiao.getId(), regiao.getNome(), regiao.getAto()),
                mimico.getPontoDeReferencia(),
                mimico.getComoChegar(),
                mimico.getRecompensa()
        );
    }
}
