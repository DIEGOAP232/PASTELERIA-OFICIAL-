package com.esencia.backend.infrastructure.persistence.entities;

import com.esencia.backend.domain.model.Pago;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pago")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Integer idPago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    private PedidoEntity pedido;

    @Column(name = "metodo", nullable = false)
    @Enumerated(EnumType.STRING)
    private Pago.MetodoPago metodo; // Usando enum del dominio

    @Column(name = "monto", nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private Pago.EstadoPago estado = Pago.EstadoPago.PENDIENTE; // Usando enum del dominio

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @PrePersist
    protected void onCreate() {
        if (this.fecha == null) this.fecha = LocalDateTime.now();
    }

    // Conversión a dominio
    public Pago toDomain() {
        return new Pago(
            this.idPago,
            this.pedido != null ? this.pedido.toDomain() : null,
            this.metodo,
            this.monto,
            this.estado,
            this.fecha
        );
    }

    // Conversión desde dominio
    public static PagoEntity fromDomain(Pago pago) {
        PagoEntity entity = new PagoEntity();
        entity.setIdPago(pago.getIdPago());
        entity.setPedido(pago.getPedido() != null ? PedidoEntity.fromDomain(pago.getPedido()) : null);
        entity.setMetodo(pago.getMetodo());
        entity.setMonto(pago.getMonto());
        entity.setEstado(pago.getEstado());
        entity.setFecha(pago.getFecha());
        return entity;
    }
}
