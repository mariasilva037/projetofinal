package com.biblioteca.api.dto;

public record TokenResponseDTO(
        String token,
        String tipo,
        long expiraEmMs
) {
}