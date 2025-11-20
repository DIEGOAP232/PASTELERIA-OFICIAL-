package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Pago;

public interface PagoRepository {
    List<Pago> findAll();
    Optional<Pago> findById(Integer id);
    Pago save(Pago pago);
    Pago update(Integer id, Pago pago);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}