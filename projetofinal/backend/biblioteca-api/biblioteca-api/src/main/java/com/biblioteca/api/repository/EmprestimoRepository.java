package com.biblioteca.api.repository;

import com.biblioteca.api.entity.Emprestimo;
import com.biblioteca.api.entity.StatusEmprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Integer> {
    Page<Emprestimo> findByStatus(StatusEmprestimo status, Pageable pageable);
    Page<Emprestimo> findByUsuarioId(Integer usuarioId, Pageable pageable);
    Page<Emprestimo> findByUsuarioIdAndStatus(Integer usuarioId, StatusEmprestimo status, Pageable pageable);
}