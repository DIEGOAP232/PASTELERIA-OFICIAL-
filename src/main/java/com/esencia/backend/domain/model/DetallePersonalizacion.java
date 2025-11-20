package com.esencia.backend.domain.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePersonalizacion {
    private Integer idDetallePers;
    private DetallePedido detallePedido;
    private Personalizacion personalizacion;
}
