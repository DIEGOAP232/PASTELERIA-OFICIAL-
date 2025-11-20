package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Rol;

public interface RolRepository {
    List<Rol> findAll();
    Optional<Rol> findById(Integer id);
    boolean existsById(Integer id);
}