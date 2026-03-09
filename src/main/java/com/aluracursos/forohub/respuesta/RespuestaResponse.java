package com.aluracursos.forohub.respuesta;

import java.time.LocalDateTime;

public record RespuestaResponse(
        Long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        Boolean solucion,
        Long topicoId,
        String tituloTopico,
        Long autorId,
        String nombreAutor
) {
}

