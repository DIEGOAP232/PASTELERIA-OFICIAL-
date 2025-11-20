package com.esencia.backend.infrastructure.persistence.repositories;
import com.esencia.backend.infrastructure.persistence.entities.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataRolRepository extends JpaRepository<RolEntity, Integer> {
}