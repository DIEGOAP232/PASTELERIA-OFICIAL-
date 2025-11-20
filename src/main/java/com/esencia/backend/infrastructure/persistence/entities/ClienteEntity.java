package com.esencia.backend.infrastructure.persistence.entities;
import com.esencia.backend.domain.model.Cliente;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "correo", nullable = false, unique = true)
    private String correo;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "telefono")
    private String telefono;

    public Cliente toDomain() {
        return new Cliente(this.idCliente, this.correo, this.direccion, this.nombre, this.telefono);
    }

    public static ClienteEntity fromDomain(Cliente cliente) {
        ClienteEntity entity = new ClienteEntity();
        entity.setIdCliente(cliente.getIdCliente());
        entity.setCorreo(cliente.getCorreo());
        entity.setDireccion(cliente.getDireccion());
        entity.setNombre(cliente.getNombre());
        entity.setTelefono(cliente.getTelefono());
        return entity;
    }
}