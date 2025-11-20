package com.esencia.backend.domain.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    private Integer idPedido;
    private Usuario usuario;
    private LocalDateTime fecha;
    private LocalDateTime updatedAt;
    private EstadoPedido estado;
    private BigDecimal total;
    public enum EstadoPedido {
        PENDIENTE, EN_PROCESO, ENTREGADO, CANCELADO
    }
}
