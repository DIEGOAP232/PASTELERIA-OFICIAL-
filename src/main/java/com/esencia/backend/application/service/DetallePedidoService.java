package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.DetallePedidoUpdateDTO;
import com.esencia.backend.domain.model.DetallePedido;
import com.esencia.backend.domain.repository.DetallePedidoRepository;
import com.esencia.backend.domain.repository.PedidoRepository;
import com.esencia.backend.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    @Transactional(readOnly = true)
    public List<DetallePedido> getAllDetallesPedido() {
        return detallePedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public DetallePedido getDetallePedidoById(Integer id) {
        return detallePedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle de pedido no encontrado con ID: " + id));
    }

    public DetallePedido updateDetallePedido(Integer id, DetallePedidoUpdateDTO updateDto) {
        if (!detallePedidoRepository.existsById(id)) {
            throw new RuntimeException("Detalle de pedido no encontrado con ID: " + id);
        }

        if (!pedidoRepository.existsById(updateDto.getIdProducto())) {
            throw new RuntimeException("Pedido no encontrado con ID: " + updateDto.getIdProducto());
        }

        if (!productoRepository.existsById(updateDto.getIdProducto())) {
            throw new RuntimeException("Producto no encontrado con ID: " + updateDto.getIdProducto());
        }

        DetallePedido detalle = new DetallePedido();
        detalle.setPedido(pedidoRepository.findById(updateDto.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + updateDto.getIdProducto())));
        detalle.setProducto(productoRepository.findById(updateDto.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + updateDto.getIdProducto())));
        detalle.setCantidad(updateDto.getCantidad());
        detalle.setPrecioUnitario(updateDto.getPrecioUnitario());
        detalle.setSubtotal(updateDto.getSubtotal());

        return detallePedidoRepository.update(id, detalle);
    }

    public void deleteDetallePedido(Integer id) {
        if (!detallePedidoRepository.existsById(id)) {
            throw new RuntimeException("Detalle de pedido no encontrado con ID: " + id);
        }

        detallePedidoRepository.deleteById(id);
    }
}