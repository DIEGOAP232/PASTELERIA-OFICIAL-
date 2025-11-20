package com.esencia.backend.domain.repository;
import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Cliente;

public interface ClienteRepository {
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    Optional<Cliente> findByCorreo(String correo); // <-- Nuevo método
    Cliente save(Cliente cliente);
    Cliente update(Long id, Cliente cliente);
    void deleteById(Long id);
    boolean existsById(Long id);
}