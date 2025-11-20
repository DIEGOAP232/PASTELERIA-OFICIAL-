package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Notificacion;

public interface NotificacionRepository {
    List<Notificacion> findAll();
    Optional<Notificacion> findById(Integer id);
    Notificacion save(Notificacion notificacion);
    Notificacion update(Integer id, Notificacion notificacion);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}