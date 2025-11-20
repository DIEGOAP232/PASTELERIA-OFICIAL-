package com.esencia.backend.domain.model;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
	private Integer IdUsuario;
	private String nombre;
	private String apellido;
	private String email;
	private String contrasena;
	private String telefono;
	private String direccion;
	private Rol rol;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAT;
}
