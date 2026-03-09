package com.aluracursos.forohub.respuesta;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    private final RespuestaService respuestaService;

    public RespuestaController(RespuestaService respuestaService) {
        this.respuestaService = respuestaService;
    }

    @GetMapping
    public ResponseEntity<Page<RespuestaResponse>> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(respuestaService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(respuestaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<RespuestaResponse> crear(@RequestBody @Valid RespuestaRequest request,
                                                   UriComponentsBuilder uriBuilder) {
        RespuestaResponse response = respuestaService.crear(request);
        URI uri = uriBuilder.path("/respuestas/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespuestaResponse> actualizar(@PathVariable Long id,
                                                        @RequestBody @Valid RespuestaUpdateRequest request) {
        return ResponseEntity.ok(respuestaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        respuestaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
