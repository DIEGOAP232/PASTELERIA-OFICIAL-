package com.esencia.backend.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DetallePersonalizacionUpdateDTO {
    @NotNull(message = "ID de detalle de pedido es obligatorio")
    private Integer idDetallePedido;

    @NotNull(message = "ID de personalización es obligatorio")
    private Integer idPersonalizacion;
}