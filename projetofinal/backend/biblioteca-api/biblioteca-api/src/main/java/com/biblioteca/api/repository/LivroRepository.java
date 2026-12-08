package com.biblioteca.api.repository;

import com.biblioteca.api.entity.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Integer> {
    Optional<Livro> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);

    Page<Livro> findByTituloContainingIgnoreCaseAndAutorContainingIgnoreCase(
            String titulo, String autor, Pageable pageable
    );
}