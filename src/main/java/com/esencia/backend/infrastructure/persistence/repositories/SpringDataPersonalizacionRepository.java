package com.esencia.backend.infrastructure.persistence.repositories;
import com.esencia.backend.infrastructure.persistence.entities.PersonalizacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataPersonalizacionRepository extends JpaRepository<PersonalizacionEntity, Integer> {
}