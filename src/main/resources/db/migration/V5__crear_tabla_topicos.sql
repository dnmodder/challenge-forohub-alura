CREATE TABLE topicos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    mensaje LONGTEXT NOT NULL,
    fecha_creacion DATETIME NOT NULL,
    status VARCHAR(50) NOT NULL,
    autor_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,
    CONSTRAINT fk_topicos_autor FOREIGN KEY(autor_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    CONSTRAINT fk_topicos_curso FOREIGN KEY(curso_id) REFERENCES cursos(id) ON DELETE CASCADE
);


