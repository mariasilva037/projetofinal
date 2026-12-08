package com.biblioteca.api.controller;

import com.biblioteca.api.dto.LivroRequestDTO;
import com.biblioteca.api.dto.LivroResponseDTO;
import com.biblioteca.api.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivroResponseDTO criar(@Valid @RequestBody LivroRequestDTO dto) {
        return livroService.criar(dto);
    }

    @GetMapping
    public Page<LivroResponseDTO> listar(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String autor,
            @PageableDefault(size = 10, sort = "id") Pageable pageable
    ) {
        return livroService.listar(titulo, autor, pageable);
    }

    @GetMapping("/{id}")
    public LivroResponseDTO buscarPorId(@PathVariable Integer id) {
        return livroService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public LivroResponseDTO atualizar(@PathVariable Integer id, @Valid @RequestBody LivroRequestDTO dto) {
        return livroService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Integer id) {
        livroService.excluir(id);
    }
}