package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.LoginResponseDTO;
import com.esencia.backend.domain.dto.UsuarioResponseDTO;
import com.esencia.backend.domain.model.Usuario;
import com.esencia.backend.domain.repository.UsuarioRepository;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final SecretKey jwtKey;
    private final JwtParser jwtParser;

    @Value("${jwt.expiration:3600000}") // 1 hora por defecto
    private long jwtExpiration;

    public LoginResponseDTO login(String email, String contrasena) { // <-- Sin encriptación
        // Buscar usuario por email
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Credenciales incorrectas"));

        // Verificar contraseña (sin encriptar)
        if (!usuario.getContrasena().equals(contrasena)) { // <-- Comparar sin encriptar
            throw new RuntimeException("Credenciales incorrectas");
        }

        // Generar token
        String token = generateToken(usuario);

        // Crear respuesta
        UsuarioResponseDTO usuarioDTO = new UsuarioResponseDTO();
        usuarioDTO.setIdUsuario(usuario.getIdUsuario());
        usuarioDTO.setNombre(usuario.getNombre());
        usuarioDTO.setApellido(usuario.getApellido());
        usuarioDTO.setEmail(usuario.getEmail());
        usuarioDTO.setTelefono(usuario.getTelefono());
        usuarioDTO.setDireccion(usuario.getDireccion());
        usuarioDTO.setRolId(usuario.getRol().getIdRol());
        usuarioDTO.setRolNombre(usuario.getRol().getNombre());
        usuarioDTO.setCreatedAt(usuario.getCreatedAt());
        usuarioDTO.setUpdatedAt(usuario.getUpdatedAT());

        LoginResponseDTO response = new LoginResponseDTO();
        response.setToken(token);
        response.setUsuario(usuarioDTO);

        return response;
    }

    private String generateToken(Usuario usuario) {
        Instant now = Instant.now();
        Instant expiry = now.plus(jwtExpiration, ChronoUnit.MILLIS);

        return Jwts.builder()
                .subject(usuario.getEmail())
                .claim("id", usuario.getIdUsuario())
                .claim("rol", usuario.getRol().getNombre())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(jwtKey)
                .compact();
    }
}