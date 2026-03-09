package com.aluracursos.forohub.topico;

import com.aluracursos.forohub.curso.Curso;
import com.aluracursos.forohub.curso.CursoRepository;
import com.aluracursos.forohub.usuario.Usuario;
import com.aluracursos.forohub.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Page<TopicoResponse> listarTopicos(Pageable pageable) {
        return topicoRepository.findAll(pageable)
                .map(this::convertirAResponse);
    }

    public Page<TopicoResponse> listarTopicos(String curso, Integer year, Pageable pageable) {
        return topicoRepository.buscarPorCursoYYear(curso, year, pageable)
                .map(this::convertirAResponse);
    }

    public TopicoResponse obtenerTopicoPorId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado con ID: " + id));
        return convertirAResponse(topico);
    }

    @Transactional
    public TopicoResponse actualizarTopico(Long id, TopicoUpdateRequest request) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado con ID: " + id));

        if (!topico.getTitulo().equals(request.titulo()) || !topico.getMensaje().equals(request.mensaje())) {
            if (topicoRepository.existsByTituloAndMensaje(request.titulo(), request.mensaje())) {
                throw new IllegalArgumentException("Ya existe otro tópico con el mismo título y mensaje");
            }
        }

        Curso curso = cursoRepository.findByNombre(request.nombreCurso())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado: " + request.nombreCurso()));

        topico.actualizar(request.titulo(), request.mensaje(), curso);

        topicoRepository.save(topico);
        return convertirAResponse(topico);
    }

    @Transactional
    public void eliminarTopico(Long id) {
        if (!topicoRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("Tópico no encontrado con ID: " + id);
        }

        topicoRepository.deleteById(id);
    }

    private TopicoResponse convertirAResponse(Topico topico) {
        return new TopicoResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        );
    }

    @Transactional
    public Topico registrarTopico(TopicoRequest request) {
        if (topicoRepository.existsByTituloAndMensaje(request.titulo(), request.mensaje())) {
            throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje");
        }

        Curso curso = cursoRepository.findByNombre(request.nombreCurso())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado: " + request.nombreCurso()));

        Usuario autor = usuarioRepository.findById(1L)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Topico topico = new Topico(
                null,
                request.titulo(),
                request.mensaje(),
                LocalDateTime.now(),
                "ABIERTO",
                autor,
                curso,
                null
        );

        return topicoRepository.save(topico);
    }
}

