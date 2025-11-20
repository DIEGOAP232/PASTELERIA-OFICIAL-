package com.esencia.backend.domain.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    private Long idCliente;
    private String correo;
    private String direccion;
    private String nombre;
    private String telefono;
}
