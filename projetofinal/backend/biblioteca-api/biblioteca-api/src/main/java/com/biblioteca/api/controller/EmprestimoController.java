package com.biblioteca.api.controller;

import com.biblioteca.api.dto.EmprestimoRequestDTO;
import com.biblioteca.api.dto.EmprestimoResponseDTO;
import com.biblioteca.api.entity.StatusEmprestimo;
import com.biblioteca.api.service.EmprestimoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emprestimos")
@RequiredArgsConstructor
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmprestimoResponseDTO registrar(@Valid @RequestBody EmprestimoRequestDTO dto) {
        return emprestimoService.registrar(dto);
    }

    @GetMapping
    public Page<EmprestimoResponseDTO> listar(
            @RequestParam(required = false) Integer usuarioId,
            @RequestParam(required = false) StatusEmprestimo status,
            @PageableDefault(size = 10, sort = "id") Pageable pageable
    ) {
        return emprestimoService.listar(usuarioId, status, pageable);
    }

    @PatchMapping("/{id}/devolver")
    public EmprestimoResponseDTO devolver(@PathVariable Integer id) {
        return emprestimoService.devolver(id);
    }
}