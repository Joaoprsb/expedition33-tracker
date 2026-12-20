package com.joaoprsb.expedition33tracker.dtos;

import com.joaoprsb.expedition33tracker.entities.Regiao;
import com.joaoprsb.expedition33tracker.enums.Ato;

public record RegiaoResponseDto(
        Long id,
        String nome,
        Ato ato,
        boolean opcional,
        String descricao
) {
    public static RegiaoResponseDto de(Regiao regiao) {
        return new RegiaoResponseDto(
                regiao.getId(),
                regiao.getNome(),
                regiao.getAto(),
                regiao.isOpcional(),
                regiao.getDescricao()
        );
    }
}
