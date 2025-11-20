package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.DetallePersonalizacionUpdateDTO;
import com.esencia.backend.domain.model.DetallePersonalizacion;
import com.esencia.backend.domain.repository.DetallePedidoRepository;
import com.esencia.backend.domain.repository.DetallePersonalizacionRepository;
import com.esencia.backend.domain.repository.PersonalizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DetallePersonalizacionService {

    private final DetallePersonalizacionRepository detallePersRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final PersonalizacionRepository personalizacionRepository;

    @Transactional(readOnly = true)
    public List<DetallePersonalizacion> getAllDetallesPersonalizacion() {
        return detallePersRepository.findAll();
    }

    @Transactional(readOnly = true)
    public DetallePersonalizacion getDetallePersonalizacionById(Integer id) {
        return detallePersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle de personalización no encontrado con ID: " + id));
    }

    public DetallePersonalizacion updateDetallePersonalizacion(Integer id, DetallePersonalizacionUpdateDTO updateDto) {
        if (!detallePersRepository.existsById(id)) {
            throw new RuntimeException("Detalle de personalización no encontrado con ID: " + id);
        }

        if (!detallePedidoRepository.existsById(updateDto.getIdDetallePedido())) {
            throw new RuntimeException("Detalle de pedido no encontrado con ID: " + updateDto.getIdDetallePedido());
        }

        if (!personalizacionRepository.existsById(updateDto.getIdPersonalizacion())) {
            throw new RuntimeException("Personalización no encontrada con ID: " + updateDto.getIdPersonalizacion());
        }

        DetallePersonalizacion detalle = new DetallePersonalizacion();
        detalle.setDetallePedido(detallePedidoRepository.findById(updateDto.getIdDetallePedido())
                .orElseThrow(() -> new RuntimeException("Detalle de pedido no encontrado con ID: " + updateDto.getIdDetallePedido())));
        detalle.setPersonalizacion(personalizacionRepository.findById(updateDto.getIdPersonalizacion())
                .orElseThrow(() -> new RuntimeException("Personalización no encontrada con ID: " + updateDto.getIdPersonalizacion())));

        return detallePersRepository.update(id, detalle);
    }

    public void deleteDetallePersonalizacion(Integer id) {
        if (!detallePersRepository.existsById(id)) {
            throw new RuntimeException("Detalle de personalización no encontrado con ID: " + id);
        }

        detallePersRepository.deleteById(id);
    }
}