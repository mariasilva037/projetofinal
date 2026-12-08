package com.biblioteca.api.controller;

import com.biblioteca.api.dto.LoginRequestDTO;
import com.biblioteca.api.dto.TokenResponseDTO;
import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.repository.UsuarioRepository;
import com.biblioteca.api.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    @Value("${app.jwt.expiration-ms}")
    private long expirationMs;

    @PostMapping("/login")
    public TokenResponseDTO login(@Valid @RequestBody LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuário não encontrado"));

        if (usuario.getPerfil() != dto.perfil()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Perfil incompatível com o usuário");
        }

        String token = jwtService.gerarToken(
                usuario.getEmail(),
                Map.of(
                        "usuarioId", usuario.getId(),
                        "nome", usuario.getNome(),
                        "perfil", usuario.getPerfil().name()
                )
        );

        return new TokenResponseDTO(token, "Bearer", expirationMs);
    }
}