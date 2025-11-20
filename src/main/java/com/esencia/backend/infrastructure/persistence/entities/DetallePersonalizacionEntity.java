package com.esencia.backend.infrastructure.persistence.entities;
import com.esencia.backend.domain.model.DetallePersonalizacion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detallepersonalizacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePersonalizacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_pers")
    private Integer idDetallePers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_detalle_pedido", nullable = false)
    private DetallePedidoEntity detallePedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_personalizacion", nullable = false)
    private PersonalizacionEntity personalizacion;

    public DetallePersonalizacion toDomain() {
        return new DetallePersonalizacion(
            this.idDetallePers,
            this.detallePedido != null ? this.detallePedido.toDomain() : null,
            this.personalizacion != null ? this.personalizacion.toDomain() : null
        );
    }

    public static DetallePersonalizacionEntity fromDomain(DetallePersonalizacion detalle) {
        DetallePersonalizacionEntity entity = new DetallePersonalizacionEntity();
        entity.setIdDetallePers(detalle.getIdDetallePers());
        entity.setDetallePedido(detalle.getDetallePedido() != null ? DetallePedidoEntity.fromDomain(detalle.getDetallePedido()) : null);
        entity.setPersonalizacion(detalle.getPersonalizacion() != null ? PersonalizacionEntity.fromDomain(detalle.getPersonalizacion()) : null);
        return entity;
    }
}