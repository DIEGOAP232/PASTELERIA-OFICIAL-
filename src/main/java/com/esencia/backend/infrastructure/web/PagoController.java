package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.PagoService;
import com.esencia.backend.domain.dto.PagoCreateDTO;
import com.esencia.backend.domain.dto.PagoUpdateDTO;
import com.esencia.backend.domain.model.Pago;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService pagoService;

    @GetMapping
    public ResponseEntity<List<Pago>> getAllPagos() {
        List<Pago> pagos = pagoService.getAllPagos();
        return ResponseEntity.ok(pagos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> getPagoById(@PathVariable Integer id) {
        Pago pago = pagoService.getPagoById(id);
        return ResponseEntity.ok(pago);
    }

    @PostMapping
    public ResponseEntity<Pago> createPago(@Valid @RequestBody PagoCreateDTO createDto) {
        Pago pago = pagoService.createPago(createDto);
        return ResponseEntity.ok(pago);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pago> updatePago(@PathVariable Integer id, @Valid @RequestBody PagoUpdateDTO updateDto) {
        Pago pago = pagoService.updatePago(id, updateDto);
        return ResponseEntity.ok(pago);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePago(@PathVariable Integer id) {
        pagoService.deletePago(id);
        return ResponseEntity.noContent().build();
    }
}