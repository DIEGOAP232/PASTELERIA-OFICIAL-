package com.esencia.backend.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductoEstadoUpdateDTO {
    @NotNull(message = "Estado es obligatorio")
    private String estado;
}