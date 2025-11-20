package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Personalizacion;

public interface PersonalizacionRepository {
    List<Personalizacion> findAll();
    Optional<Personalizacion> findById(Integer id);
    Personalizacion save(Personalizacion personalizacion);
    Personalizacion update(Integer id, Personalizacion personalizacion);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}