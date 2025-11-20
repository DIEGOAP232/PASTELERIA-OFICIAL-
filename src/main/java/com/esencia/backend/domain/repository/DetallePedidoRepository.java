package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.DetallePedido;

public interface DetallePedidoRepository {
    List<DetallePedido> findAll();
    Optional<DetallePedido> findById(Integer id);
    DetallePedido save(DetallePedido detallePedido);
    DetallePedido update(Integer id, DetallePedido detallePedido);
    void deleteById(Integer id);
    boolean existsById(Integer id);
    
}