package com.esencia.backend.domain.model;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedido {
	 private Integer idDetalle;
	    private Pedido pedido;
	    private Producto producto;
	    private Integer cantidad;
	    private BigDecimal precioUnitario;
	    private BigDecimal subtotal;
}
