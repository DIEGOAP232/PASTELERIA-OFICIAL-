package com.esencia.backend.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsuarioCreateDTO {
    @NotBlank(message = "Nombre es obligatorio")
    @Size(max = 100, message = "Nombre no debe exceder los 100 caracteres")
    private String nombre;

    @NotBlank(message = "Apellido es obligatorio")
    @Size(max = 100, message = "Apellido no debe exceder los 100 caracteres")
    private String apellido;

    @NotBlank(message = "Email es obligatorio")
    @Email(message = "Email debe ser válido")
    @Size(max = 100, message = "Email no debe exceder los 100 caracteres")
    private String email;

    @NotBlank(message = "Contraseña es obligatoria")
    @Size(min = 6, message = "Contraseña debe tener al menos 6 caracteres")
    private String contrasena;

    @Size(max = 20, message = "Teléfono no debe exceder los 20 caracteres")
    private String telefono;

    @Size(max = 200, message = "Dirección no debe exceder los 200 caracteres")
    private String direccion;

    @NotNull(message = "ID de rol es obligatorio")
    private Integer rolId;
}