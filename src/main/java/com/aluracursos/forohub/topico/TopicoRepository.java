package com.aluracursos.forohub.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    @Query("SELECT t FROM Topico t WHERE " +
           "(:curso IS NULL OR LOWER(t.curso.nombre) LIKE LOWER(CONCAT('%', :curso, '%'))) AND " +
           "(:year IS NULL OR YEAR(t.fechaCreacion) = :year) " +
           "ORDER BY t.fechaCreacion ASC")
    Page<Topico> buscarPorCursoYYear(
            @Param("curso") String curso,
            @Param("year") Integer year,
            Pageable pageable);
}


