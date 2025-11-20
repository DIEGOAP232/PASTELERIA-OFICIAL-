package com.esencia.backend.infrastructure.persistence.repositories;
import com.esencia.backend.infrastructure.persistence.entities.CategoriaProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataCategoriaProductoRepository extends JpaRepository<CategoriaProductoEntity, Integer> {
}