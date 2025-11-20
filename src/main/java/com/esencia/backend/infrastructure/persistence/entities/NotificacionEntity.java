package com.esencia.backend.infrastructure.persistence.entities;
import com.esencia.backend.domain.model.Notificacion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Entity
@Table(name = "notificacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacion")
    private Integer idNotificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private UsuarioEntity usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pedido", nullable = false)
    private PedidoEntity pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pago")
    private PagoEntity pago;

    @Column(name = "mensaje", nullable = false)
    private String mensaje;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private Notificacion.TipoNotificacion tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Notificacion.EstadoNotificacion estado = Notificacion.EstadoNotificacion.PENDIENTE;

    @Column(name = "fecha_envio", nullable = false)
    private LocalDateTime fechaEnvio;

    @PrePersist
    protected void onCreate() {
        if (this.fechaEnvio == null) this.fechaEnvio = LocalDateTime.now();
    }

    // Conversión a dominio
    public Notificacion toDomain() {
        return new Notificacion(
            this.idNotificacion,
            this.usuario != null ? this.usuario.toDomain() : null,
            this.pedido != null ? this.pedido.toDomain() : null,
            this.pago != null ? this.pago.toDomain() : null,
            this.mensaje,
            this.tipo,
            this.estado,
            this.fechaEnvio
        );
    }

    // Conversión desde dominio
    public static NotificacionEntity fromDomain(Notificacion notificacion) {
        NotificacionEntity entity = new NotificacionEntity();
        entity.setIdNotificacion(notificacion.getIdNotificacion());
        entity.setUsuario(notificacion.getUsuario() != null ? UsuarioEntity.fromDomain(notificacion.getUsuario()) : null);
        entity.setPedido(notificacion.getPedido() != null ? PedidoEntity.fromDomain(notificacion.getPedido()) : null);
        entity.setPago(notificacion.getPago() != null ? PagoEntity.fromDomain(notificacion.getPago()) : null);
        entity.setMensaje(notificacion.getMensaje());
        entity.setTipo(notificacion.getTipo());
        entity.setEstado(notificacion.getEstado());
        entity.setFechaEnvio(notificacion.getFechaEnvio());
        return entity;
    }
}

