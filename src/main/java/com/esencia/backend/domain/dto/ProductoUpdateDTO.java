package com.esencia.backend.domain.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductoUpdateDTO {
    @Size(max = 100, message = "Nombre no debe exceder los 100 caracteres")
    private String nombre;

    @Size(max = 500, message = "Descripción no debe exceder los 500 caracteres")
    private String descripcion;

    @DecimalMin(value = "0.0", inclusive = false, message = "Precio base debe ser mayor a 0")
    private BigDecimal precioBase;

    private String estado;

    private Integer idCategoria;
}