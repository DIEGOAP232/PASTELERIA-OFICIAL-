package com.esencia.backend.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificacionUpdateDTO {
    private Integer idUsuario;

    @NotNull(message = "ID de pedido es obligatorio")
    private Integer idPedido;

    private Integer idPago;

    @NotBlank(message = "Mensaje es obligatorio")
    private String mensaje;

    @NotBlank(message = "Tipo de notificación es obligatorio")
    private String tipo;

    @NotBlank(message = "Estado de notificación es obligatorio")
    private String estado;
}