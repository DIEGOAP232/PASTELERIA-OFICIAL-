package com.esencia.backend.domain.model;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
	private Integer idProducto;
    private String nombre;
    private String descripcion;
    private BigDecimal precioBase;
    private EstadoProducto estado;
    private CategoriaProducto categoria;
    public enum EstadoProducto {
        ACTIVO, INACTIVO
    }
}
