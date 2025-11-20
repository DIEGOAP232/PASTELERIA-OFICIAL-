package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.DetallePersonalizacion;

public interface DetallePersonalizacionRepository {
    List<DetallePersonalizacion> findAll();
    Optional<DetallePersonalizacion> findById(Integer id);
    DetallePersonalizacion save(DetallePersonalizacion detallePersonalizacion);
    DetallePersonalizacion update(Integer id, DetallePersonalizacion detallePersonalizacion);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}