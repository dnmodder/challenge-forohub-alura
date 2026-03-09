package com.aluracursos.forohub.respuesta;

import com.aluracursos.forohub.topico.Topico;
import com.aluracursos.forohub.topico.TopicoRepository;
import com.aluracursos.forohub.usuario.Usuario;
import com.aluracursos.forohub.usuario.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class RespuestaService {

    private final RespuestaRepository respuestaRepository;
    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;

    public RespuestaService(RespuestaRepository respuestaRepository,
                            TopicoRepository topicoRepository,
                            UsuarioRepository usuarioRepository) {
        this.respuestaRepository = respuestaRepository;
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Page<RespuestaResponse> listar(Pageable pageable) {
        return respuestaRepository.findAll(pageable).map(this::toResponse);
    }

    public RespuestaResponse obtenerPorId(Long id) {
        Respuesta respuesta = respuestaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Respuesta no encontrada con ID: " + id));
        return toResponse(respuesta);
    }

    @Transactional
    public RespuestaResponse crear(RespuestaRequest request) {
        Topico topico = topicoRepository.findById(request.topicoId())
                .orElseThrow(() -> new IllegalArgumentException("Topico no encontrado con ID: " + request.topicoId()));
        Usuario autor = usuarioRepository.findById(request.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + request.autorId()));

        Respuesta respuesta = new Respuesta(
                null,
                request.mensaje(),
                LocalDateTime.now(),
                request.solucion() != null ? request.solucion() : false,
                topico,
                autor);

        respuestaRepository.save(respuesta);
        return toResponse(respuesta);
    }

    @Transactional
    public RespuestaResponse actualizar(Long id, RespuestaUpdateRequest request) {
        Respuesta respuesta = respuestaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Respuesta no encontrada con ID: " + id));

        respuesta.actualizar(request.mensaje(), request.solucion());
        respuestaRepository.save(respuesta);
        return toResponse(respuesta);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!respuestaRepository.existsById(id)) {
            throw new IllegalArgumentException("Respuesta no encontrada con ID: " + id);
        }
        respuestaRepository.deleteById(id);
    }

    private RespuestaResponse toResponse(Respuesta respuesta) {
        return new RespuestaResponse(
                respuesta.getId(),
                respuesta.getMensaje(),
                respuesta.getFechaCreacion(),
                respuesta.getSolucion(),
                respuesta.getTopico().getId(),
                respuesta.getTopico().getTitulo(),
                respuesta.getAutor().getId(),
                respuesta.getAutor().getNombre());
    }
}
