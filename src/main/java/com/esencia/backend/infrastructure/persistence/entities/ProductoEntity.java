package com.esencia.backend.infrastructure.persistence.entities;

import java.math.BigDecimal;

import com.esencia.backend.domain.model.Producto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Integer idProducto;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "precio_base", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioBase;

    @Column(name = "estado", columnDefinition = "ENUM('ACTIVO', 'INACTIVO') DEFAULT 'ACTIVO'")
    @Enumerated(EnumType.STRING)
    private Producto.EstadoProducto estado = Producto.EstadoProducto.ACTIVO; // usar enum del dominio

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria")
    private CategoriaProductoEntity categoria;

    // Conversión a dominio
    public Producto toDomain() {
        return new Producto(
            this.idProducto,
            this.nombre,
            this.descripcion,
            this.precioBase,
            this.estado,
            this.categoria != null ? this.categoria.toDomain() : null
        );
    }

    public static ProductoEntity fromDomain(Producto producto) {
        ProductoEntity entity = new ProductoEntity();
        entity.setIdProducto(producto.getIdProducto());
        entity.setNombre(producto.getNombre());
        entity.setDescripcion(producto.getDescripcion());
        entity.setPrecioBase(producto.getPrecioBase());
        entity.setEstado(producto.getEstado());
        entity.setCategoria(producto.getCategoria() != null ? CategoriaProductoEntity.fromDomain(producto.getCategoria()) : null);
        return entity;
    }
}
