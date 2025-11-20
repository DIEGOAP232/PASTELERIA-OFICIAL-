package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.CategoriaProducto;

public interface CategoriaProductoRepository {
    List<CategoriaProducto> findAll();
    Optional<CategoriaProducto> findById(Integer id);
    CategoriaProducto save(CategoriaProducto categoriaProducto);
    CategoriaProducto update(Integer id, CategoriaProducto categoriaProducto);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}