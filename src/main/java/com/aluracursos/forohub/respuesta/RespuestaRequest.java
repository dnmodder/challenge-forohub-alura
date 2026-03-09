package com.aluracursos.forohub.respuesta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RespuestaRequest(
        @NotBlank(message = "El mensaje es obligatorio")
        String mensaje,

        @NotNull(message = "El id del topico es obligatorio")
        Long topicoId,

        @NotNull(message = "El id del autor es obligatorio")
        Long autorId,

        Boolean solucion
) {
}

