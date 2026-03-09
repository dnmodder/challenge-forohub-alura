package com.aluracursos.forohub.usuario;

import com.aluracursos.forohub.perfil.Perfil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Page<UsuarioResponse> listar(Pageable pageable) {
        return usuarioRepository.findAll(pageable).map(this::toResponse);
    }

    public UsuarioResponse obtenerPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));
        return toResponse(usuario);
    }

    public UsuarioResponse obtenerPorCorreo(String correoElectronico) {
        Usuario usuario = usuarioRepository.findByCorreoElectronico(correoElectronico)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con correo: " + correoElectronico));
        return toResponse(usuario);
    }

    @Transactional
    public UsuarioResponse crear(UsuarioRequest request) {
        if (usuarioRepository.existsByCorreoElectronico(request.correoElectronico())) {
            throw new IllegalArgumentException("Ya existe un usuario con el correo: " + request.correoElectronico());
        }

        Usuario usuario = new Usuario(
                null,
                request.nombre(),
                request.correoElectronico(),
                passwordEncoder.encode(request.contrasena()),
                Collections.emptySet());

        usuarioRepository.save(usuario);
        return toResponse(usuario);
    }

    @Transactional
    public UsuarioResponse actualizar(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));

        if (!usuario.getCorreoElectronico().equals(request.correoElectronico())
                && usuarioRepository.existsByCorreoElectronico(request.correoElectronico())) {
            throw new IllegalArgumentException("Ya existe un usuario con el correo: " + request.correoElectronico());
        }

        usuario.actualizar(
                request.nombre(),
                request.correoElectronico(),
                passwordEncoder.encode(request.contrasena()));

        usuarioRepository.save(usuario);
        return toResponse(usuario);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        List<String> perfiles = usuario.getPerfiles() == null
                ? List.of()
                : usuario.getPerfiles().stream().map(Perfil::getNombre).toList();

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreoElectronico(),
                perfiles);
    }
}
