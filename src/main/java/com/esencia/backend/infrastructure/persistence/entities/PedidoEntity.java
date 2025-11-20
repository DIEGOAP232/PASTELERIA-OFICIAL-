package com.esencia.backend.infrastructure.persistence.entities;

import com.esencia.backend.domain.model.Pedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer idPedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private UsuarioEntity usuario;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private Pedido.EstadoPedido estado = Pedido.EstadoPedido.PENDIENTE; // usar enum del dominio

    @Column(name = "total", nullable = false, precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @PrePersist
    protected void onCreate() {
        if (this.fecha == null) this.fecha = LocalDateTime.now();
        if (this.updatedAt == null) this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Conversión a dominio
    public Pedido toDomain() {
        return new Pedido(
            this.idPedido,
            this.usuario != null ? this.usuario.toDomain() : null,
            this.fecha,
            this.updatedAt,
            this.estado,
            this.total
        );
    }

    // Conversión desde dominio
    public static PedidoEntity fromDomain(Pedido pedido) {
        PedidoEntity entity = new PedidoEntity();
        entity.setIdPedido(pedido.getIdPedido());
        entity.setUsuario(pedido.getUsuario() != null ? UsuarioEntity.fromDomain(pedido.getUsuario()) : null);
        entity.setFecha(pedido.getFecha());
        entity.setUpdatedAt(pedido.getUpdatedAt());
        entity.setEstado(pedido.getEstado());
        entity.setTotal(
                pedido.getTotal() != null 
                    ? pedido.getTotal() 
                    : BigDecimal.ZERO
            );        return entity;
    }
}
