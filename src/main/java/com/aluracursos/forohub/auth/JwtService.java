package com.aluracursos.forohub.auth;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expirationMs;

    public String generarToken(UsuarioAutenticado usuario) {
        Instant ahora = Instant.now();
        Instant expiracion = ahora.plusMillis(expirationMs);

        return JWT.create()
                .withSubject(usuario.getUsername())
                .withClaim("nombre", usuario.getNombreUsuario())
                .withClaim("perfiles", usuario.getPerfiles())
                .withIssuedAt(Date.from(ahora))
                .withExpiresAt(Date.from(expiracion))
                .sign(Algorithm.HMAC256(secret));
    }

    public String extraerUsername(String token) {
        return decodificar(token).getSubject();
    }

    public boolean esTokenValido(String token) {
        try {
            decodificar(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    private DecodedJWT decodificar(String token) {
        return JWT.require(Algorithm.HMAC256(secret))
                .build()
                .verify(token);
    }
}
