package com.esencia.backend.domain.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DetallePedidoCreateDTO {
    @NotNull(message = "ID de producto es obligatorio")
    private Integer idProducto;

    @NotNull(message = "Cantidad es obligatoria")
    @Positive(message = "Cantidad debe ser mayor a 0")
    private Integer cantidad;

    @NotNull(message = "Precio unitario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "Precio unitario debe ser mayor a 0")
    private BigDecimal precioUnitario;

    @NotNull(message = "Subtotal es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "Subtotal debe ser mayor a 0")
    private BigDecimal subtotal;
}