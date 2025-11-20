package com.esencia.backend.infrastructure.persistence.entities;
import com.esencia.backend.domain.model.CategoriaProducto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categoria_producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    public CategoriaProducto toDomain() {
        return new CategoriaProducto(this.idCategoria, this.nombre, this.descripcion);
    }

    public static CategoriaProductoEntity fromDomain(CategoriaProducto categoria) {
        CategoriaProductoEntity entity = new CategoriaProductoEntity();
        entity.setIdCategoria(categoria.getIdCategoria());
        entity.setNombre(categoria.getNombre());
        entity.setDescripcion(categoria.getDescripcion());
        return entity;
    }
}