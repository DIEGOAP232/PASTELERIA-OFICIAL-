package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.CategoriaProductoCreateDTO;
import com.esencia.backend.domain.dto.CategoriaProductoUpdateDTO;
import com.esencia.backend.domain.model.CategoriaProducto;
import com.esencia.backend.domain.repository.CategoriaProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoriaProductoService {

    private final CategoriaProductoRepository categoriaRepository;

    @Transactional(readOnly = true)
    public List<CategoriaProducto> getAllCategorias() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CategoriaProducto getCategoriaById(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
    }

    public CategoriaProducto createCategoria(CategoriaProductoCreateDTO createDto) {
        CategoriaProducto categoria = new CategoriaProducto();
        categoria.setNombre(createDto.getNombre());
        categoria.setDescripcion(createDto.getDescripcion());

        return categoriaRepository.save(categoria);
    }

    public CategoriaProducto updateCategoria(Integer id, CategoriaProductoUpdateDTO updateDto) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada con ID: " + id);
        }

        CategoriaProducto categoria = new CategoriaProducto();
        categoria.setNombre(updateDto.getNombre());
        categoria.setDescripcion(updateDto.getDescripcion());

        return categoriaRepository.update(id, categoria);
    }

    public void deleteCategoria(Integer id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada con ID: " + id);
        }

        categoriaRepository.deleteById(id);
    }
}