package com.esencia.backend.domain.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PersonalizacionUpdateDTO {
    @NotNull(message = "ID de producto es obligatorio")
    private Integer idProducto;

    @NotBlank(message = "Tipo de personalización es obligatorio")
    @Size(max = 50, message = "Tipo no debe exceder los 50 caracteres")
    private String tipo;

    @NotBlank(message = "Opción de personalización es obligatoria")
    @Size(max = 100, message = "Opción no debe exceder los 100 caracteres")
    private String opcion;

    @DecimalMin(value = "0.0", inclusive = true, message = "Costo extra no puede ser negativo")
    private BigDecimal costoExtra; // <-- Cambiado a BigDecimal
}