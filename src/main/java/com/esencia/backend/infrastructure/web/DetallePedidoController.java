package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.DetallePedidoService;
import com.esencia.backend.domain.dto.DetallePedidoUpdateDTO;
import com.esencia.backend.domain.model.DetallePedido;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-pedido")
@RequiredArgsConstructor
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    @GetMapping
    public ResponseEntity<List<DetallePedido>> getAllDetallesPedido() {
        List<DetallePedido> detalles = detallePedidoService.getAllDetallesPedido();
        return ResponseEntity.ok(detalles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> getDetallePedidoById(@PathVariable Integer id) {
        DetallePedido detalle = detallePedidoService.getDetallePedidoById(id);
        return ResponseEntity.ok(detalle);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetallePedido> updateDetallePedido(@PathVariable Integer id, @Valid @RequestBody DetallePedidoUpdateDTO updateDto) {
        DetallePedido detalle = detallePedidoService.updateDetallePedido(id, updateDto);
        return ResponseEntity.ok(detalle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetallePedido(@PathVariable Integer id) {
        detallePedidoService.deleteDetallePedido(id);
        return ResponseEntity.noContent().build();
    }
}