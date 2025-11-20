package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.PedidoCreateDTO;
import com.esencia.backend.domain.model.*;
import com.esencia.backend.domain.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final DetallePedidoRepository detallePedidoRepository;

    @Transactional(readOnly = true)
    public List<Pedido> getAllPedidos() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Pedido getPedidoById(Integer id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));
    }

    public Pedido createPedido(PedidoCreateDTO createDto) {
        // Verificar que el usuario exista
        Usuario usuario = usuarioRepository.findById(createDto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + createDto.getIdUsuario()));

        // Crear pedido
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado(Pedido.EstadoPedido.PENDIENTE);
        pedido.setTotal(BigDecimal.ZERO); // <-- Cambiado a BigDecimal

        Pedido savedPedido = pedidoRepository.save(pedido);

        BigDecimal total = BigDecimal.ZERO;
        for (var detalleDto : createDto.getDetalles()) {
            Producto producto = productoRepository.findById(detalleDto.getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + detalleDto.getIdProducto()));

            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(savedPedido);
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDto.getCantidad());
            detalle.setPrecioUnitario(detalleDto.getPrecioUnitario()); // <-- BigDecimal
            detalle.setSubtotal(detalleDto.getSubtotal()); // <-- BigDecimal

            detallePedidoRepository.save(detalle);
            total = total.add(detalle.getSubtotal());
        }

        // Actualizar total del pedido
        savedPedido.setTotal(total);
        return pedidoRepository.update(savedPedido.getIdPedido(), savedPedido);
    }

    public void deletePedido(Integer id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido no encontrado con ID: " + id);
        }

        pedidoRepository.deleteById(id);
    }
}