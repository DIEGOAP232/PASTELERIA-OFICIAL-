package com.esencia.backend.domain.model;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Personalizacion {
    private Integer idPersonalizacion;
    private Producto producto;
    private String tipo;
    private String opcion;
    private BigDecimal costoExtra;
}
