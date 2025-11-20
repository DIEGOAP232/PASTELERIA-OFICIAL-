package com.esencia.backend.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoriaProductoUpdateDTO {
    @NotBlank(message = "Nombre es obligatorio")
    @Size(max = 100, message = "Nombre no debe exceder los 100 caracteres")
    private String nombre;

    @Size(max = 200, message = "Descripción no debe exceder los 200 caracteres")
    private String descripcion;
}