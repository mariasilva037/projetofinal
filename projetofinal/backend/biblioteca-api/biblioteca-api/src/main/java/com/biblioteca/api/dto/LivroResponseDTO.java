package com.biblioteca.api.dto;

import com.biblioteca.api.entity.Livro;

import java.time.LocalDateTime;

public record LivroResponseDTO(
        Integer id,
        String titulo,
        String autor,
        String isbn,
        Integer quantidadeDisponivel,
        LocalDateTime criadoEm
) {
    public static LivroResponseDTO fromEntity(Livro livro) {
        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getIsbn(),
                livro.getQuantidadeDisponivel(),
                livro.getCriadoEm()
        );
    }
}