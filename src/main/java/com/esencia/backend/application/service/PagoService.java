package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.PagoCreateDTO;
import com.esencia.backend.domain.dto.PagoUpdateDTO;
import com.esencia.backend.domain.model.Pago;
import com.esencia.backend.domain.repository.PagoRepository;
import com.esencia.backend.domain.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PagoService {

    private final PagoRepository pagoRepository;
    private final PedidoRepository pedidoRepository;

    @Transactional(readOnly = true)
    public List<Pago> getAllPagos() {
        return pagoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Pago getPagoById(Integer id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado con ID: " + id));
    }

    public Pago createPago(PagoCreateDTO createDto) {
        if (!pedidoRepository.existsById(createDto.getIdPedido())) {
            throw new RuntimeException("Pedido no encontrado con ID: " + createDto.getIdPedido());
        }

        Pago pago = new Pago();
        pago.setPedido(pedidoRepository.findById(createDto.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + createDto.getIdPedido())));
        pago.setMetodo(Pago.MetodoPago.valueOf(createDto.getMetodo()));
        pago.setMonto(createDto.getMonto()); // <-- BigDecimal
        pago.setEstado(Pago.EstadoPago.PENDIENTE);
        pago.setFecha(LocalDateTime.now());

        return pagoRepository.save(pago);
    }

    public Pago updatePago(Integer id, PagoUpdateDTO updateDto) {
        if (!pagoRepository.existsById(id)) {
            throw new RuntimeException("Pago no encontrado con ID: " + id);
        }

        if (updateDto.getIdPedido() != null && !pedidoRepository.existsById(updateDto.getIdPedido())) {
            throw new RuntimeException("Pedido no encontrado con ID: " + updateDto.getIdPedido());
        }

        Pago pago = new Pago();
        pago.setPedido(pedidoRepository.findById(updateDto.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + updateDto.getIdPedido())));
        pago.setMetodo(Pago.MetodoPago.valueOf(updateDto.getMetodo()));
        pago.setMonto(updateDto.getMonto()); // <-- BigDecimal
        pago.setEstado(Pago.EstadoPago.valueOf(updateDto.getEstado()));

        return pagoRepository.update(id, pago);
    }

    public void deletePago(Integer id) {
        if (!pagoRepository.existsById(id)) {
            throw new RuntimeException("Pago no encontrado con ID: " + id);
        }

        pagoRepository.deleteById(id);
    }
}