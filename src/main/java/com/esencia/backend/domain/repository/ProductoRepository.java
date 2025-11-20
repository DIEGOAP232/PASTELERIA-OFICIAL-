package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Producto;

public interface ProductoRepository {
    List<Producto> findAll();
    Optional<Producto> findById(Integer id);
    Producto save(Producto producto);
    Producto update(Integer id, Producto producto);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}