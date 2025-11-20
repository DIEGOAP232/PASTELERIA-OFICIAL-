package com.esencia.backend.domain.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaProducto {
	 private Integer idCategoria;
	 private String nombre;
	 private String descripcion;
}
