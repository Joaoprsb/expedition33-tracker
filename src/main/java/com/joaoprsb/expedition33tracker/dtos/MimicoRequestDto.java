package com.joaoprsb.expedition33tracker.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MimicoRequestDto(
    @NotBlank(message = "O nome é obrigatório.")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
    String nome,

    @NotBlank(message = "A região é obrigatória.")
    @Size(max = 100, message = "A região deve ter no máximo 100 caracteres.")
    String regiao,

    Boolean coletado,

    @Size(max = 1000, message = "As anotações devem ter no máximo 1000 caracteres.")
    String anotacoes
){}
