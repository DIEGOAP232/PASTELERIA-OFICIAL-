package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.PersonalizacionService;
import com.esencia.backend.domain.dto.PersonalizacionCreateDTO;
import com.esencia.backend.domain.dto.PersonalizacionUpdateDTO;
import com.esencia.backend.domain.model.Personalizacion;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personalizaciones")
@RequiredArgsConstructor
public class PersonalizacionController {

    private final PersonalizacionService personalizacionService;

    @GetMapping
    public ResponseEntity<List<Personalizacion>> getAllPersonalizaciones() {
        List<Personalizacion> personalizaciones = personalizacionService.getAllPersonalizaciones();
        return ResponseEntity.ok(personalizaciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Personalizacion> getPersonalizacionById(@PathVariable Integer id) {
        Personalizacion personalizacion = personalizacionService.getPersonalizacionById(id);
        return ResponseEntity.ok(personalizacion);
    }

    @PostMapping
    public ResponseEntity<Personalizacion> createPersonalizacion(@Valid @RequestBody PersonalizacionCreateDTO createDto) {
        Personalizacion personalizacion = personalizacionService.createPersonalizacion(createDto);
        return ResponseEntity.ok(personalizacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Personalizacion> updatePersonalizacion(@PathVariable Integer id, @Valid @RequestBody PersonalizacionUpdateDTO updateDto) {
        Personalizacion personalizacion = personalizacionService.updatePersonalizacion(id, updateDto);
        return ResponseEntity.ok(personalizacion);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePersonalizacion(@PathVariable Integer id) {
        personalizacionService.deletePersonalizacion(id);
        return ResponseEntity.noContent().build();
    }
}