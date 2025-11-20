package com.esencia.backend.infrastructure.persistence.entities;

import com.esencia.backend.domain.model.Personalizacion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "personalizacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonalizacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_personalizacion")
    private Integer idPersonalizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private ProductoEntity producto;

    @Column(name = "tipo", nullable = false) // ej: "Color", "Tamaño"
    private String tipo;

    @Column(name = "opcion", nullable = false) // ej: "Rojo", "XL"
    private String opcion;

    @Column(name = "costo_extra", precision = 10, scale = 2)
    private BigDecimal costoExtra = BigDecimal.ZERO;

    public Personalizacion toDomain() {
        return new Personalizacion(
            this.idPersonalizacion,
            this.producto != null ? this.producto.toDomain() : null,
            this.tipo,
            this.opcion,
            this.costoExtra
        );
    }

    public static PersonalizacionEntity fromDomain(Personalizacion personalizacion) {
        PersonalizacionEntity entity = new PersonalizacionEntity();
        entity.setIdPersonalizacion(personalizacion.getIdPersonalizacion());
        entity.setProducto(personalizacion.getProducto() != null ? ProductoEntity.fromDomain(personalizacion.getProducto()) : null);
        entity.setTipo(personalizacion.getTipo());
        entity.setOpcion(personalizacion.getOpcion());
        entity.setCostoExtra(personalizacion.getCostoExtra());
        return entity;
    }
}