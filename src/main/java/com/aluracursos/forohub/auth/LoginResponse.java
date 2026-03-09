package com.aluracursos.forohub.auth;

public record LoginResponse(
        String token,
        String tipo
) {
}
