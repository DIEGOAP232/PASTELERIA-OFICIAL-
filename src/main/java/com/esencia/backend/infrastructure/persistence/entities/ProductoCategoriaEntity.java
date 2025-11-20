package com.esencia.backend.infrastructure.persistence.entities;
import com.esencia.backend.domain.model.Producto;
import com.esencia.backend.domain.model.CategoriaProducto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "producto_categoria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoCategoriaEntity {

    @EmbeddedId
    private ProductoCategoriaId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idProducto")
    @JoinColumn(name = "id_producto", nullable = false)
    private ProductoEntity producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idCategoria")
    @JoinColumn(name = "id_categoria", nullable = false)
    private CategoriaProductoEntity categoria;

    public Producto toDomain() {
        return this.producto != null ? this.producto.toDomain() : null;
    }

    public CategoriaProducto toDomainCategoria() {
        return this.categoria != null ? this.categoria.toDomain() : null;
    }
}

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
class ProductoCategoriaId implements java.io.Serializable {
    @Column(name = "id_producto")
    private Integer idProducto;

    @Column(name = "id_categoria")
    private Integer idCategoria;
}