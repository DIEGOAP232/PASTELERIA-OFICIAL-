package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.ProductoService;
import com.esencia.backend.domain.dto.ProductoCreateDTO;
import com.esencia.backend.domain.dto.ProductoEstadoUpdateDTO;
import com.esencia.backend.domain.dto.ProductoUpdateDTO;
import com.esencia.backend.domain.model.Producto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<Producto>> getAllProductos() {
        List<Producto> productos = productoService.getAllProductos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable("id") Integer id) {
        Producto producto = productoService.getProductoById(id);
        return ResponseEntity.ok(producto);
    }

    @PostMapping
    public ResponseEntity<Producto> createProducto(@Valid @RequestBody ProductoCreateDTO createDto) {
        Producto producto = productoService.createProducto(createDto);
        return ResponseEntity.ok(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable("id") Integer id, @Valid @RequestBody ProductoUpdateDTO updateDto) {
        Producto producto = productoService.updateProducto(id, updateDto);
        return ResponseEntity.ok(producto);
    }
    
    @PutMapping("/{id}/estado")
    public ResponseEntity<Producto> updateProductoEstado(@PathVariable("id") Integer id, @Valid @RequestBody ProductoEstadoUpdateDTO estadoUpdateDto) {
        try {
            Producto producto = productoService.updateProductoEstado(id, estadoUpdateDto.getEstado());
            return ResponseEntity.ok(producto);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable("id") Integer id) {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}