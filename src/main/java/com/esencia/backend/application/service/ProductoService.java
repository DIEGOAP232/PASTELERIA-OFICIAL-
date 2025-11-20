package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.ProductoCreateDTO;
import com.esencia.backend.domain.dto.ProductoUpdateDTO;
import com.esencia.backend.domain.model.Producto;
import com.esencia.backend.domain.repository.CategoriaProductoRepository;
import com.esencia.backend.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaProductoRepository categoriaRepository;

    @Transactional(readOnly = true)
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Producto getProductoById(Integer id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    public Producto createProducto(ProductoCreateDTO createDto) {
        if (!categoriaRepository.existsById(createDto.getIdCategoria())) {
            throw new RuntimeException("Categoría no encontrada con ID: " + createDto.getIdCategoria());
        }

        Producto producto = new Producto();
        producto.setNombre(createDto.getNombre());
        producto.setDescripcion(createDto.getDescripcion());
        producto.setPrecioBase(createDto.getPrecioBase());
        producto.setEstado(Producto.EstadoProducto.ACTIVO);
        producto.setCategoria(categoriaRepository.findById(createDto.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + createDto.getIdCategoria())));

        return productoRepository.save(producto);
    }

    public Producto updateProducto(Integer id, ProductoUpdateDTO updateDto) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con ID: " + id);
        }

        // Obtener el producto existente
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));

        // Actualizar solo los campos que no son nulos
        if (updateDto.getNombre() != null) {
            productoExistente.setNombre(updateDto.getNombre());
        }
        if (updateDto.getDescripcion() != null) {
            productoExistente.setDescripcion(updateDto.getDescripcion());
        }
        if (updateDto.getPrecioBase() != null) {
            productoExistente.setPrecioBase(updateDto.getPrecioBase());
        }
        if (updateDto.getEstado() != null) {
            productoExistente.setEstado(Producto.EstadoProducto.valueOf(updateDto.getEstado()));
        }
        if (updateDto.getIdCategoria() != null) {
            if (!categoriaRepository.existsById(updateDto.getIdCategoria())) {
                throw new RuntimeException("Categoría no encontrada con ID: " + updateDto.getIdCategoria());
            }
            productoExistente.setCategoria(categoriaRepository.findById(updateDto.getIdCategoria())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + updateDto.getIdCategoria())));
        }

        return productoRepository.update(id, productoExistente);
    }

    public Producto updateProductoEstado(Integer id, String estado) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con ID: " + id);
        }

        Producto producto = productoRepository.findById(id).orElseThrow();
        producto.setEstado(Producto.EstadoProducto.valueOf(estado));

        return productoRepository.update(id, producto);
    }

    public void deleteProducto(Integer id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con ID: " + id);
        }

        productoRepository.deleteById(id);
    }
}