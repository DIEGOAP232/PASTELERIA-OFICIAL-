package com.esencia.backend.domain.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class PedidoCreateDTO {
    @NotNull(message = "ID de usuario es obligatorio")
    private Integer idUsuario;

    @Valid
    @NotNull(message = "Detalles del pedido son obligatorios")
    private List<DetallePedidoCreateDTO> detalles;
}