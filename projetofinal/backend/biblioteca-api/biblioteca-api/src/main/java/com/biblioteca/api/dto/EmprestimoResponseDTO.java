package com.biblioteca.api.dto;

import com.biblioteca.api.entity.Emprestimo;
import com.biblioteca.api.entity.StatusEmprestimo;

import java.time.LocalDate;

public record EmprestimoResponseDTO(
        Integer id,
        Integer usuarioId,
        String usuarioNome,
        Integer livroId,
        String livroTitulo,
        LocalDate dataEmprestimo,
        LocalDate dataPrevistaDevolucao,
        LocalDate dataDevolucao,
        StatusEmprestimo status
) {
    public static EmprestimoResponseDTO fromEntity(Emprestimo emprestimo) {
        return new EmprestimoResponseDTO(
                emprestimo.getId(),
                emprestimo.getUsuario().getId(),
                emprestimo.getUsuario().getNome(),
                emprestimo.getLivro().getId(),
                emprestimo.getLivro().getTitulo(),
                emprestimo.getDataEmprestimo(),
                emprestimo.getDataPrevistaDevolucao(),
                emprestimo.getDataDevolucao(),
                emprestimo.getStatus()
        );
    }
}