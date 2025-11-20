package com.esencia.backend.domain.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pago {
    private Integer idPago;
    private Pedido pedido;
    private MetodoPago metodo;
    private BigDecimal monto;
    private EstadoPago estado;
    private LocalDateTime fecha;
    public enum MetodoPago { TARJETA, TRANSFERENCIA, EFECTIVO, PAYPAL }
    public enum EstadoPago { PENDIENTE, COMPLETADO, FALLIDO, DEVUELTO }
}
