package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.PersonalizacionCreateDTO;
import com.esencia.backend.domain.dto.PersonalizacionUpdateDTO;
import com.esencia.backend.domain.model.Personalizacion;
import com.esencia.backend.domain.repository.PersonalizacionRepository;
import com.esencia.backend.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PersonalizacionService {

    private final PersonalizacionRepository personalizacionRepository;
    private final ProductoRepository productoRepository;

    @Transactional(readOnly = true)
    public List<Personalizacion> getAllPersonalizaciones() {
        return personalizacionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Personalizacion getPersonalizacionById(Integer id) {
        return personalizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personalización no encontrada con ID: " + id));
    }

    public Personalizacion createPersonalizacion(PersonalizacionCreateDTO createDto) {
        if (!productoRepository.existsById(createDto.getIdProducto())) {
            throw new RuntimeException("Producto no encontrado con ID: " + createDto.getIdProducto());
        }

        Personalizacion personalizacion = new Personalizacion();
        personalizacion.setProducto(productoRepository.findById(createDto.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + createDto.getIdProducto())));
        personalizacion.setTipo(createDto.getTipo());
        personalizacion.setOpcion(createDto.getOpcion());
        personalizacion.setCostoExtra(createDto.getCostoExtra());

        return personalizacionRepository.save(personalizacion);
    }

    public Personalizacion updatePersonalizacion(Integer id, PersonalizacionUpdateDTO updateDto) {
        if (!personalizacionRepository.existsById(id)) {
            throw new RuntimeException("Personalización no encontrada con ID: " + id);
        }

        if (updateDto.getIdProducto() != null && !productoRepository.existsById(updateDto.getIdProducto())) {
            throw new RuntimeException("Producto no encontrado con ID: " + updateDto.getIdProducto());
        }

        Personalizacion personalizacion = new Personalizacion();
        personalizacion.setProducto(productoRepository.findById(updateDto.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + updateDto.getIdProducto())));
        personalizacion.setTipo(updateDto.getTipo());
        personalizacion.setOpcion(updateDto.getOpcion());
        personalizacion.setCostoExtra(updateDto.getCostoExtra());

        return personalizacionRepository.update(id, personalizacion);
    }

    public void deletePersonalizacion(Integer id) {
        if (!personalizacionRepository.existsById(id)) {
            throw new RuntimeException("Personalización no encontrada con ID: " + id);
        }

        personalizacionRepository.deleteById(id);
    }
}