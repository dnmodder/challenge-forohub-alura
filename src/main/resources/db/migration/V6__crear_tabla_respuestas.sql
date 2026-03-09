CREATE TABLE respuestas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    mensaje LONGTEXT NOT NULL,
    fecha_creacion DATETIME NOT NULL,
    solucion TINYINT(1) NOT NULL DEFAULT 0,
    topico_id BIGINT NOT NULL,
    autor_id BIGINT NOT NULL,
    CONSTRAINT fk_respuestas_topico FOREIGN KEY(topico_id) REFERENCES topicos(id) ON DELETE CASCADE,
    CONSTRAINT fk_respuestas_autor FOREIGN KEY(autor_id) REFERENCES usuarios(id) ON DELETE CASCADE
);


