package com.biblioteca.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LivroRequestDTO(
        @NotBlank(message = "Título é obrigatório")
        @Size(max = 160, message = "Título deve ter no máximo 160 caracteres")
        String titulo,

        @NotBlank(message = "Autor é obrigatório")
        @Size(max = 120, message = "Autor deve ter no máximo 120 caracteres")
        String autor,

        @NotBlank(message = "ISBN é obrigatório")
        @Size(max = 20, message = "ISBN deve ter no máximo 20 caracteres")
        String isbn,

        @NotNull(message = "Quantidade disponível é obrigatória")
        @Min(value = 0, message = "Quantidade disponível não pode ser negativa")
        Integer quantidadeDisponivel
) {
}