package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.DetallePersonalizacionService;
import com.esencia.backend.domain.dto.DetallePersonalizacionUpdateDTO;
import com.esencia.backend.domain.model.DetallePersonalizacion;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-personalizacion")
@RequiredArgsConstructor
public class DetallePersonalizacionController {

    private final DetallePersonalizacionService detallePersService;

    @GetMapping
    public ResponseEntity<List<DetallePersonalizacion>> getAllDetallesPersonalizacion() {
        List<DetallePersonalizacion> detalles = detallePersService.getAllDetallesPersonalizacion();
        return ResponseEntity.ok(detalles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallePersonalizacion> getDetallePersonalizacionById(@PathVariable Integer id) {
        DetallePersonalizacion detalle = detallePersService.getDetallePersonalizacionById(id);
        return ResponseEntity.ok(detalle);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetallePersonalizacion> updateDetallePersonalizacion(@PathVariable Integer id, @Valid @RequestBody DetallePersonalizacionUpdateDTO updateDto) {
        DetallePersonalizacion detalle = detallePersService.updateDetallePersonalizacion(id, updateDto);
        return ResponseEntity.ok(detalle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetallePersonalizacion(@PathVariable Integer id) {
        detallePersService.deleteDetallePersonalizacion(id);
        return ResponseEntity.noContent().build();
    }
}