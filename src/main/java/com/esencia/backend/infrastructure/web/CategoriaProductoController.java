package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.CategoriaProductoService;
import com.esencia.backend.domain.dto.CategoriaProductoCreateDTO;
import com.esencia.backend.domain.dto.CategoriaProductoUpdateDTO;
import com.esencia.backend.domain.model.CategoriaProducto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaProductoController {

    private final CategoriaProductoService categoriaService;

    @GetMapping
    public ResponseEntity<List<CategoriaProducto>> getAllCategorias() {
        List<CategoriaProducto> categorias = categoriaService.getAllCategorias();
        return ResponseEntity.ok(categorias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaProducto> getCategoriaById(@PathVariable Integer id) {
        CategoriaProducto categoria = categoriaService.getCategoriaById(id);
        return ResponseEntity.ok(categoria);
    }

    @PostMapping
    public ResponseEntity<CategoriaProducto> createCategoria(@Valid @RequestBody CategoriaProductoCreateDTO createDto) {
        CategoriaProducto categoria = categoriaService.createCategoria(createDto);
        return ResponseEntity.ok(categoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaProducto> updateCategoria(@PathVariable Integer id, @Valid @RequestBody CategoriaProductoUpdateDTO updateDto) {
        CategoriaProducto categoria = categoriaService.updateCategoria(id, updateDto);
        return ResponseEntity.ok(categoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategoria(@PathVariable Integer id) {
        categoriaService.deleteCategoria(id);
        return ResponseEntity.noContent().build();
    }
}