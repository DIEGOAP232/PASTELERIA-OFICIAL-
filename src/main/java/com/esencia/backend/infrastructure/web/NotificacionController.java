package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.NotificacionService;
import com.esencia.backend.domain.dto.NotificacionCreateDTO;
import com.esencia.backend.domain.dto.NotificacionUpdateDTO;
import com.esencia.backend.domain.model.Notificacion;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService notificacionService;

    @GetMapping
    public ResponseEntity<List<Notificacion>> getAllNotificaciones() {
        List<Notificacion> notificaciones = notificacionService.getAllNotificaciones();
        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notificacion> getNotificacionById(@PathVariable Integer id) {
    	Notificacion notificacion = notificacionService.getNotificacionById(id);
        return ResponseEntity.ok(notificacion);
    }

    @PostMapping
    public ResponseEntity<Notificacion> createNotificacion(@Valid @RequestBody NotificacionCreateDTO createDto) {
    	Notificacion notificacion = notificacionService.createNotificacion(createDto);
        return ResponseEntity.ok(notificacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Notificacion> updateNotificacion(@PathVariable Integer id, @Valid @RequestBody NotificacionUpdateDTO updateDto) {
    	Notificacion notificacion = notificacionService.updateNotificacion(id, updateDto);
        return ResponseEntity.ok(notificacion);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotificacion(@PathVariable Integer id) {
        notificacionService.deleteNotificacion(id);
        return ResponseEntity.noContent().build();
    }
}