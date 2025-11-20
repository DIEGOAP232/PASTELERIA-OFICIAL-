package com.esencia.backend.domain.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductoCreateDTO {
    @NotBlank(message = "Nombre es obligatorio")
    @Size(max = 100, message = "Nombre no debe exceder los 100 caracteres")
    private String nombre;

    @Size(max = 500, message = "Descripción no debe exceder los 500 caracteres")
    private String descripcion;

    @NotNull(message = "Precio base es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "Precio base debe ser mayor a 0")
    private BigDecimal precioBase;

    @NotNull(message = "ID de categoría es obligatorio")
    private Integer idCategoria;
}