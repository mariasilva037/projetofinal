package com.biblioteca.api.service;

import com.biblioteca.api.dto.LivroRequestDTO;
import com.biblioteca.api.dto.LivroResponseDTO;
import com.biblioteca.api.entity.Livro;
import com.biblioteca.api.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;

    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO dto) {
        if (livroRepository.existsByIsbn(dto.isbn())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um livro cadastrado com este ISBN");
        }

        Livro livro = Livro.builder()
                .titulo(dto.titulo())
                .autor(dto.autor())
                .isbn(dto.isbn())
                .quantidadeDisponivel(dto.quantidadeDisponivel())
                .build();

        return LivroResponseDTO.fromEntity(livroRepository.save(livro));
    }

    @Transactional(readOnly = true)
    public Page<LivroResponseDTO> listar(String titulo, String autor, Pageable pageable) {
        String filtroTitulo = titulo == null ? "" : titulo.trim();
        String filtroAutor = autor == null ? "" : autor.trim();

        return livroRepository
                .findByTituloContainingIgnoreCaseAndAutorContainingIgnoreCase(filtroTitulo, filtroAutor, pageable)
                .map(LivroResponseDTO::fromEntity);
    }

    @Transactional(readOnly = true)
    public LivroResponseDTO buscarPorId(Integer id) {
        Livro livro = buscarEntidadePorId(id);
        return LivroResponseDTO.fromEntity(livro);
    }

    @Transactional
    public LivroResponseDTO atualizar(Integer id, LivroRequestDTO dto) {
        Livro livro = buscarEntidadePorId(id);

        livroRepository.findByIsbn(dto.isbn())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "ISBN já utilizado por outro livro");
                });

        livro.setTitulo(dto.titulo());
        livro.setAutor(dto.autor());
        livro.setIsbn(dto.isbn());
        livro.setQuantidadeDisponivel(dto.quantidadeDisponivel());

        return LivroResponseDTO.fromEntity(livroRepository.save(livro));
    }

    @Transactional
    public void excluir(Integer id) {
        Livro livro = buscarEntidadePorId(id);
        livroRepository.delete(livro);
    }

    @Transactional(readOnly = true)
    public Livro buscarEntidadePorId(Integer id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado"));
    }
}