-- Datos iniciales de prueba (fusion de V7 + V8)

-- Perfiles
INSERT INTO perfiles (nombre) VALUES ('ESTUDIANTE');
INSERT INTO perfiles (nombre) VALUES ('ADMINISTRADOR');
INSERT INTO perfiles (nombre) VALUES ('MODERADOR');

-- Usuarios
INSERT INTO usuarios (nombre, correo_electronico, contrasena) VALUES
('Ana Garcia', 'ana.garcia@forohub.com', '{noop}123456'),
('Carlos Ruiz', 'carlos.ruiz@forohub.com', '{noop}123456'),
('Maria Lopez', 'maria.lopez@forohub.com', '{noop}123456'),
('Juan Perez', 'juan.perez@forohub.com', '{noop}123456'),
('Laura Martinez', 'laura.martinez@forohub.com', '{noop}123456');

-- Perfiles por usuario
INSERT INTO usuarios_perfiles (usuario_id, perfil_id) VALUES
(1, 1),
(2, 2),
(3, 1),
(4, 1),
(5, 1);

-- Cursos
INSERT INTO cursos (nombre, categoria) VALUES ('Spring Boot', 'Backend');
INSERT INTO cursos (nombre, categoria) VALUES ('Java Avanzado', 'Backend');
INSERT INTO cursos (nombre, categoria) VALUES ('React', 'Frontend');
INSERT INTO cursos (nombre, categoria) VALUES ('Python Basico', 'Backend');
INSERT INTO cursos (nombre, categoria) VALUES ('JavaScript Moderno', 'Frontend');
INSERT INTO cursos (nombre, categoria) VALUES ('Docker y Kubernetes', 'DevOps');
INSERT INTO cursos (nombre, categoria) VALUES ('MySQL Avanzado', 'Base de Datos');
INSERT INTO cursos (nombre, categoria) VALUES ('Angular', 'Frontend');
INSERT INTO cursos (nombre, categoria) VALUES ('Vue.js', 'Frontend');
INSERT INTO cursos (nombre, categoria) VALUES ('Node.js', 'Backend');
INSERT INTO cursos (nombre, categoria) VALUES ('MongoDB', 'Base de Datos');
INSERT INTO cursos (nombre, categoria) VALUES ('AWS Cloud', 'Cloud Computing');

-- Topicos
INSERT INTO topicos (titulo, mensaje, fecha_creacion, status, autor_id, curso_id) VALUES
('Como configurar Spring Security?', 'Necesito ayuda para configurar autenticacion JWT en Spring Boot. He intentado varias configuraciones pero no funciona.', '2026-03-01 09:30:00', 'ABIERTO', 1, 1),
('Error con @Transactional', 'Cuando uso @Transactional en mi servicio, las transacciones no se estan haciendo rollback correctamente.', '2026-03-01 10:15:00', 'ABIERTO', 2, 1),
('Consultas personalizadas en JPA', 'Cual es la mejor forma de hacer consultas personalizadas en Spring Data JPA?', '2026-03-01 11:20:00', 'CERRADO', 3, 2),
('Problema con CORS', 'Mi aplicacion React no puede conectarse al backend Spring Boot por problemas de CORS.', '2026-03-02 08:45:00', 'ABIERTO', 4, 1),
('Buenas practicas REST API', 'Cuales son las mejores practicas para disenar una API REST en Java?', '2026-03-02 14:30:00', 'ABIERTO', 5, 2),
('Diferencia entre @Component y @Service', 'No entiendo bien la diferencia entre estas anotaciones. Cuando usar cada una?', '2026-03-02 16:00:00', 'CERRADO', 5, 1),
('Manejo de excepciones global', 'Como implementar un manejador de excepciones global en Spring Boot?', '2026-03-03 09:00:00', 'ABIERTO', 1, 1),
('Optimizacion de queries', 'Mis consultas a la base de datos son muy lentas. Como puedo optimizarlas?', '2026-03-03 10:30:00', 'ABIERTO', 2, 2),
('Validaciones con Bean Validation', 'Como usar correctamente las anotaciones de validacion en Spring?', '2026-03-03 13:45:00', 'CERRADO', 3, 1),
('Paginacion en Spring Data', 'Necesito implementar paginacion en mi API. Cual es la forma correcta?', '2026-03-03 15:20:00', 'ABIERTO', 4, 1);

-- Respuestas
INSERT INTO respuestas (mensaje, fecha_creacion, solucion, topico_id, autor_id) VALUES
('Puedes usar la clase SecurityFilterChain de Spring Security 6. Te comparto un ejemplo...', '2026-03-01 10:00:00', 0, 1, 3),
('Asegurate de que tu clase tenga @Service y que el metodo sea publico', '2026-03-01 11:00:00', 1, 2, 5),
('Tienes que agregar @EnableTransactionManagement en tu configuracion', '2026-03-01 11:30:00', 0, 2, 3),
('Usa @Query con JPQL o query methods. Aqui un ejemplo: @Query("SELECT u FROM Usuario u WHERE...")', '2026-03-01 12:00:00', 1, 3, 1),
('Tienes que configurar CORS en tu SecurityConfig. Usa corsConfigurer.allowedOrigins("http://localhost:3000")', '2026-03-02 09:30:00', 0, 4, 3),
('Tambien puedes usar @CrossOrigin en el controlador', '2026-03-02 10:00:00', 1, 4, 2),
('Sigue los principios REST: recursos como sustantivos, verbos HTTP correctos, codigos de estado apropiados', '2026-03-02 15:00:00', 1, 5, 1),
('@Component es generico, @Service indica que es logica de negocio. Semanticamente son iguales pero @Service es mas descriptivo', '2026-03-02 16:30:00', 1, 6, 3),
('Usa @RestControllerAdvice con @ExceptionHandler. Te permite manejar excepciones de forma centralizada', '2026-03-03 09:45:00', 1, 7, 1),
('Crea indices en las columnas que usas en WHERE, JOIN y ORDER BY', '2026-03-03 11:00:00', 0, 8, 3),
('Usa EXPLAIN para analizar tus queries y ver donde esta el problema', '2026-03-03 11:30:00', 1, 8, 5),
('Puedes usar @Valid en tus DTOs junto con @NotBlank, @NotNull, @Size, etc.', '2026-03-03 14:00:00', 1, 9, 1),
('No olvides manejar los errores de validacion con un @ExceptionHandler', '2026-03-03 14:30:00', 0, 9, 2),
('Usa Pageable como parametro en tu controlador y repository.findAll(pageable)', '2026-03-03 15:45:00', 1, 10, 3),
('Tambien puedes personalizar el tamano con @PageableDefault(size = 20)', '2026-03-03 16:00:00', 0, 10, 5);
