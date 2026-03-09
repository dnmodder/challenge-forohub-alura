package com.aluracursos.forohub.auth;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    private final AuthenticationConfiguration authConfig;
    private final JwtService jwtService;

    public AutenticacionController(AuthenticationConfiguration authConfig,
                                   JwtService jwtService) {
        this.authConfig = authConfig;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request)
            throws IllegalStateException {
        AuthenticationManager authManager = authConfig.getAuthenticationManager();
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.contrasena()));

        var principal = auth.getPrincipal();
        if (!(principal instanceof UsuarioAutenticado usuario)) {
            throw new IllegalStateException("Principal de autenticación inválido");
        }

        String jwt = jwtService.generarToken(usuario);
        return ResponseEntity.ok(new LoginResponse(jwt, "Bearer"));
    }
}
