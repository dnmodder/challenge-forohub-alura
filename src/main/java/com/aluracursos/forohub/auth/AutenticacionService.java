package com.aluracursos.forohub.auth;

import com.aluracursos.forohub.usuario.Usuario;
import com.aluracursos.forohub.usuario.UsuarioRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionService implements UserDetailsService {

    private final UsuarioRepository repository;

    public AutenticacionService(UsuarioRepository usuarioRepository) {
        this.repository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username)
            throws UsernameNotFoundException {
        Usuario usuario = repository.findByCorreoElectronico(username)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciales invalidas"));
        return new UsuarioAutenticado(usuario);
    }
}
