package com.aluracursos.forohub.usuario;

import java.util.List;

public record UsuarioResponse(
        Long id,
        String nombre,
        String correoElectronico,
        List<String> perfiles
) {
}

