package com.aluracursos.forohub.curso;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Page<CursoResponse> listar(Pageable pageable) {
        return cursoRepository.findAll(pageable)
                .map(this::toResponse);
    }

    public CursoResponse obtenerPorId(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado con ID: " + id));
        return toResponse(curso);
    }

    @Transactional
    public CursoResponse crear(CursoRequest request) {
        if (cursoRepository.existsByNombre(request.nombre())) {
            throw new IllegalArgumentException("Ya existe un curso con el nombre: " + request.nombre());
        }

        Curso curso = new Curso(null, request.nombre(), request.categoria());
        cursoRepository.save(curso);
        return toResponse(curso);
    }

    @Transactional
    public CursoResponse actualizar(Long id, CursoRequest request) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado con ID: " + id));

        if (!curso.getNombre().equals(request.nombre()) && cursoRepository.existsByNombre(request.nombre())) {
            throw new IllegalArgumentException("Ya existe un curso con el nombre: " + request.nombre());
        }

        curso.actualizar(request.nombre(), request.categoria());
        cursoRepository.save(curso);
        return toResponse(curso);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new IllegalArgumentException("Curso no encontrado con ID: " + id);
        }
        cursoRepository.deleteById(id);
    }

    private CursoResponse toResponse(Curso curso) {
        return new CursoResponse(curso.getId(), curso.getNombre(), curso.getCategoria());
    }
}
