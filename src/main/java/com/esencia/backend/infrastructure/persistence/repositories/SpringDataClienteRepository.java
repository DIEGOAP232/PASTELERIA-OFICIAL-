package com.esencia.backend.infrastructure.persistence.repositories;
import com.esencia.backend.infrastructure.persistence.entities.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SpringDataClienteRepository extends JpaRepository<ClienteEntity, Long> {
    Optional<ClienteEntity> findByCorreo(String correo); // <-- Nuevo método
}