package com.esencia.backend.domain.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UsuarioResponseDTO {
    private Integer idUsuario;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;
    private Integer rolId;
    private String rolNombre; // <-- Asegúrate de incluir el nombre del rol
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}