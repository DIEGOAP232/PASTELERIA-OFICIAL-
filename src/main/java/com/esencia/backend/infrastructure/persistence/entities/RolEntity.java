package com.esencia.backend.infrastructure.persistence.entities;
import com.esencia.backend.domain.model.Rol;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rol")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Integer idRol;

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    public Rol toDomain() {
        return new Rol(this.idRol, this.nombre);
    }

    public static RolEntity fromDomain(Rol rol) {
        RolEntity entity = new RolEntity();
        entity.setIdRol(rol.getIdRol());
        entity.setNombre(rol.getNombre());
        return entity;
    }
}