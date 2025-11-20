package com.esencia.backend.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteUpdateDTO {
    @NotBlank(message = "Correo es obligatorio")
    @Email(message = "Correo debe ser válido")
    @Size(max = 255, message = "Correo no debe exceder los 255 caracteres")
    private String correo;

    @Size(max = 255, message = "Dirección no debe exceder los 255 caracteres")
    private String direccion;

    @NotBlank(message = "Nombre es obligatorio")
    @Size(max = 255, message = "Nombre no debe exceder los 255 caracteres")
    private String nombre;

    @Size(max = 255, message = "Teléfono no debe exceder los 255 caracteres")
    private String telefono;
}
