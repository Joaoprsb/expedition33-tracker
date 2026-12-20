package com.joaoprsb.expedition33tracker.dtos;

import com.joaoprsb.expedition33tracker.enums.Ato;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegiaoRequestDto(
        @NotBlank(message = "O nome da região é obrigatório.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        Ato ato,

        Boolean opcional,

        @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres.")
        String descricao
) {
}
