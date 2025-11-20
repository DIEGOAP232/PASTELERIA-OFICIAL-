package com.esencia.backend.domain.model;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notificacion {
    private Integer idNotificacion;
    private Usuario usuario;
    private Pedido pedido;
    private Pago pago;
    private String mensaje;
    private TipoNotificacion tipo;
    private EstadoNotificacion estado;
    private LocalDateTime fechaEnvio;
    public enum TipoNotificacion { PEDIDO, PAGO, ENVIO, ALERTA }
    public enum EstadoNotificacion { PENDIENTE, LEIDA, ARCHIVADA }
}
