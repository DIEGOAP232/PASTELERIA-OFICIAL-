package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.NotificacionCreateDTO;
import com.esencia.backend.domain.dto.NotificacionUpdateDTO;
import com.esencia.backend.domain.model.Notificacion;
import com.esencia.backend.domain.repository.NotificacionRepository;
import com.esencia.backend.domain.repository.PagoRepository;
import com.esencia.backend.domain.repository.PedidoRepository;
import com.esencia.backend.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final PedidoRepository pedidoRepository;
    private final PagoRepository pagoRepository;

    @Transactional(readOnly = true)
    public List<Notificacion> getAllNotificaciones() {
        return notificacionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Notificacion getNotificacionById(Integer id) {
        return notificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificación no encontrada con ID: " + id));
    }

    public Notificacion createNotificacion(NotificacionCreateDTO createDto) {
        if (createDto.getIdUsuario() != null && !usuarioRepository.existsById(createDto.getIdUsuario())) {
            throw new RuntimeException("Usuario no encontrado con ID: " + createDto.getIdUsuario());
        }

        if (!pedidoRepository.existsById(createDto.getIdPedido())) {
            throw new RuntimeException("Pedido no encontrado con ID: " + createDto.getIdPedido());
        }

        if (createDto.getIdPago() != null && !pagoRepository.existsById(createDto.getIdPago())) {
            throw new RuntimeException("Pago no encontrado con ID: " + createDto.getIdPago());
        }

        Notificacion notificacion = new Notificacion();
        if (createDto.getIdUsuario() != null) {
            notificacion.setUsuario(usuarioRepository.findById(createDto.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + createDto.getIdUsuario())));
        }
        notificacion.setPedido(pedidoRepository.findById(createDto.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + createDto.getIdPedido())));
        if (createDto.getIdPago() != null) {
            notificacion.setPago(pagoRepository.findById(createDto.getIdPago())
                    .orElseThrow(() -> new RuntimeException("Pago no encontrado con ID: " + createDto.getIdPago())));
        }
        notificacion.setMensaje(createDto.getMensaje());
        notificacion.setTipo(Notificacion.TipoNotificacion.valueOf(createDto.getTipo()));
        notificacion.setEstado(Notificacion.EstadoNotificacion.PENDIENTE);
        notificacion.setFechaEnvio(LocalDateTime.now());

        return notificacionRepository.save(notificacion);
    }

    public Notificacion updateNotificacion(Integer id, NotificacionUpdateDTO updateDto) {
        if (!notificacionRepository.existsById(id)) {
            throw new RuntimeException("Notificación no encontrada con ID: " + id);
        }

        if (updateDto.getIdUsuario() != null && !usuarioRepository.existsById(updateDto.getIdUsuario())) {
            throw new RuntimeException("Usuario no encontrado con ID: " + updateDto.getIdUsuario());
        }

        if (updateDto.getIdPedido() != null && !pedidoRepository.existsById(updateDto.getIdPedido())) {
            throw new RuntimeException("Pedido no encontrado con ID: " + updateDto.getIdPedido());
        }

        if (updateDto.getIdPago() != null && !pagoRepository.existsById(updateDto.getIdPago())) {
            throw new RuntimeException("Pago no encontrado con ID: " + updateDto.getIdPago());
        }

        Notificacion notificacion = new Notificacion();
        if (updateDto.getIdUsuario() != null) {
            notificacion.setUsuario(usuarioRepository.findById(updateDto.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + updateDto.getIdUsuario())));
        }
        if (updateDto.getIdPedido() != null) {
            notificacion.setPedido(pedidoRepository.findById(updateDto.getIdPedido())
                    .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + updateDto.getIdPedido())));
        }
        if (updateDto.getIdPago() != null) {
            notificacion.setPago(pagoRepository.findById(updateDto.getIdPago())
                    .orElseThrow(() -> new RuntimeException("Pago no encontrado con ID: " + updateDto.getIdPago())));
        }
        notificacion.setMensaje(updateDto.getMensaje());
        notificacion.setTipo(Notificacion.TipoNotificacion.valueOf(updateDto.getTipo()));
        notificacion.setEstado(Notificacion.EstadoNotificacion.valueOf(updateDto.getEstado()));

        return notificacionRepository.update(id, notificacion);
    }

    public void deleteNotificacion(Integer id) {
        if (!notificacionRepository.existsById(id)) {
            throw new RuntimeException("Notificación no encontrada con ID: " + id);
        }

        notificacionRepository.deleteById(id);
    }
}