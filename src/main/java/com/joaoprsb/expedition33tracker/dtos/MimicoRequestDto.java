package com.joaoprsb.expedition33tracker.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record MimicoRequestDto(
    @NotBlank(message = "O nome é obrigatório.")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
    String nome,

    @NotNull(message = "O ID da região é obrigatório.")
    @Positive(message = "O ID da região deve ser positivo.")
    Long regiaoId,

    @Size(max = 200, message = "O ponto de referência deve ter no máximo 200 caracteres.")
    String pontoDeReferencia,

    @Size(max = 200, message = "As instruções de acesso devem ter no máximo 200 caracteres.")
    String comoChegar,

    @Size(max = 150, message = "A recompensa deve ter no máximo 150 caracteres.")
    String recompensa
){}
