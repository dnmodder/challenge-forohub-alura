package com.aluracursos.forohub.topico;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @GetMapping
    public Page<TopicoResponse> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer year,
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {

        if (curso != null || year != null) {
            return topicoService.listarTopicos(curso, year, pageable);
        }
        return topicoService.listarTopicos(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponse> obtenerPorId(@PathVariable Long id) {
        TopicoResponse topico = topicoService.obtenerTopicoPorId(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid TopicoUpdateRequest request) {

        TopicoResponse topico = topicoService.actualizarTopico(id, request);
        return ResponseEntity.ok(topico);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<TopicoResponse> registrar(
            @RequestBody @Valid TopicoRequest request,
            UriComponentsBuilder uriBuilder) {

        Topico topico = topicoService.registrarTopico(request);

        TopicoResponse response = new TopicoResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        );

        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(response);
    }
}

