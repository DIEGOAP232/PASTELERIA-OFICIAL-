package com.esencia.backend.domain.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private String token;
    private UsuarioResponseDTO usuario;
}