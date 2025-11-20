package com.esencia.backend.domain.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PagoUpdateDTO {
    @NotNull(message = "ID de pedido es obligatorio")
    private Integer idPedido;

    @NotBlank(message = "Método de pago es obligatorio")
    private String metodo;

    @NotNull(message = "Monto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "Monto debe ser mayor a 0")
    private BigDecimal monto; // <-- Cambiado a BigDecimal

    @NotBlank(message = "Estado de pago es obligatorio")
    private String estado;
}