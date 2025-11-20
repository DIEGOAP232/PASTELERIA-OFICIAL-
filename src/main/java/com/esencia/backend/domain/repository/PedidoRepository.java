package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Pedido;

public interface PedidoRepository {
    List<Pedido> findAll();
    Optional<Pedido> findById(Integer id);
    Pedido save(Pedido pedido);
    Pedido update(Integer id, Pedido pedido);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}