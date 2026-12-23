package com.joaoprsb.expedition33tracker.dtos;

import com.joaoprsb.expedition33tracker.entities.Personagem;

public record PersonagemResponseDto(
        Long id,
        String nome,
        String slug,
        String mecanicaPrincipal,
        String descricao,
        String imagemUrl
) {
    public static PersonagemResponseDto de(Personagem personagem) {
        return new PersonagemResponseDto(
                personagem.getId(),
                personagem.getNome(),
                personagem.getSlug(),
                personagem.getMecanicaPrincipal(),
                personagem.getDescricao(),
                personagem.getImagemUrl()
        );
    }
}
