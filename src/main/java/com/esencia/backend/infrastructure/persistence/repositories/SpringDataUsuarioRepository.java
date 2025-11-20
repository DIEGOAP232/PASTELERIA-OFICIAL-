package com.esencia.backend.infrastructure.persistence.repositories;
import com.esencia.backend.infrastructure.persistence.entities.UsuarioEntity;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface SpringDataUsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
    Optional<UsuarioEntity> findByEmail(String email);
}