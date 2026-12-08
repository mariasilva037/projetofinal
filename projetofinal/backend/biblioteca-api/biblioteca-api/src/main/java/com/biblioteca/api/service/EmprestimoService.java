package com.biblioteca.api.service;

import com.biblioteca.api.dto.EmprestimoRequestDTO;
import com.biblioteca.api.dto.EmprestimoResponseDTO;
import com.biblioteca.api.entity.Emprestimo;
import com.biblioteca.api.entity.Livro;
import com.biblioteca.api.entity.StatusEmprestimo;
import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.repository.EmprestimoRepository;
import com.biblioteca.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroService livroService;

    @Transactional
    public EmprestimoResponseDTO registrar(EmprestimoRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));

        Livro livro = livroService.buscarEntidadePorId(dto.livroId());

        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Livro sem exemplares disponíveis");
        }

        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);

        Emprestimo emprestimo = Emprestimo.builder()
                .usuario(usuario)
                .livro(livro)
                .dataEmprestimo(LocalDate.now())
                .dataPrevistaDevolucao(dto.dataPrevistaDevolucao())
                .status(StatusEmprestimo.ATIVO)
                .build();

        return EmprestimoResponseDTO.fromEntity(emprestimoRepository.save(emprestimo));
    }

    @Transactional(readOnly = true)
    public Page<EmprestimoResponseDTO> listar(Integer usuarioId, StatusEmprestimo status, Pageable pageable) {
        Page<Emprestimo> page;

        if (usuarioId != null && status != null) {
            page = emprestimoRepository.findByUsuarioIdAndStatus(usuarioId, status, pageable);
        } else if (usuarioId != null) {
            page = emprestimoRepository.findByUsuarioId(usuarioId, pageable);
        } else if (status != null) {
            page = emprestimoRepository.findByStatus(status, pageable);
        } else {
            page = emprestimoRepository.findAll(pageable);
        }

        return page.map(EmprestimoResponseDTO::fromEntity);
    }

    @Transactional
    public EmprestimoResponseDTO devolver(Integer id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empréstimo não encontrado"));

        if (emprestimo.getStatus() == StatusEmprestimo.DEVOLVIDO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Empréstimo já foi devolvido");
        }

        LocalDate hoje = LocalDate.now();
        emprestimo.setDataDevolucao(hoje);
        emprestimo.setStatus(StatusEmprestimo.DEVOLVIDO);

        Livro livro = emprestimo.getLivro();
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);

        return EmprestimoResponseDTO.fromEntity(emprestimoRepository.save(emprestimo));
    }
}