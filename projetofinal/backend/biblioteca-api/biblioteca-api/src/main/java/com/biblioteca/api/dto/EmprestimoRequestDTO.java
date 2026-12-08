package com.biblioteca.api.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EmprestimoRequestDTO(
        @NotNull(message = "ID do usuário é obrigatório")
        Integer usuarioId,

        @NotNull(message = "ID do livro é obrigatório")
        Integer livroId,

        @NotNull(message = "Data prevista de devolução é obrigatória")
        @Future(message = "Data prevista de devolução deve ser futura")
        LocalDate dataPrevistaDevolucao
) {
}