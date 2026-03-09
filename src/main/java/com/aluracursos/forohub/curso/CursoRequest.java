package com.aluracursos.forohub.curso;

import jakarta.validation.constraints.NotBlank;

public record CursoRequest(
        @NotBlank(message = "El nombre del curso es obligatorio")
        String nombre,

        @NotBlank(message = "La categoria es obligatoria")
        String categoria
) {
}

