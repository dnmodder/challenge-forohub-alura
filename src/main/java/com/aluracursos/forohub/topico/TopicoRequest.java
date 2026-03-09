package com.aluracursos.forohub.topico;

import jakarta.validation.constraints.NotBlank;

public record TopicoRequest(
        @NotBlank(message = "El título es obligatorio")
        String titulo,

        @NotBlank(message = "El mensaje es obligatorio")
        String mensaje,

        @NotBlank(message = "El nombre del curso es obligatorio")
        String nombreCurso) {
}

