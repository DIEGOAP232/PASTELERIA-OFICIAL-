package com.esencia.backend.infrastructure.persistence.entities;
import java.math.BigDecimal;

import com.esencia.backend.domain.model.DetallePedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detallepedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Integer idDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    private PedidoEntity pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private ProductoEntity producto;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "subtotal", nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    public DetallePedido toDomain() {
        return new DetallePedido(
            this.idDetalle,
            this.pedido != null ? this.pedido.toDomain() : null,
            this.producto != null ? this.producto.toDomain() : null,
            this.cantidad,
            this.precioUnitario,
            this.subtotal
        );
    }

    public static DetallePedidoEntity fromDomain(DetallePedido detalle) {
        DetallePedidoEntity entity = new DetallePedidoEntity();
        entity.setIdDetalle(detalle.getIdDetalle());
        entity.setPedido(detalle.getPedido() != null ? PedidoEntity.fromDomain(detalle.getPedido()) : null);
        entity.setProducto(detalle.getProducto() != null ? ProductoEntity.fromDomain(detalle.getProducto()) : null);
        entity.setCantidad(detalle.getCantidad());
        entity.setPrecioUnitario(detalle.getPrecioUnitario());
        entity.setSubtotal(detalle.getSubtotal());
        return entity;
    }
}