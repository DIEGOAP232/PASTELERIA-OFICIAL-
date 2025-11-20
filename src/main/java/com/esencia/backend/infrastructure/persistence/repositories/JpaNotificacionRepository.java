package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.NotificacionRepository;
import com.esencia.backend.domain.model.Notificacion;
import com.esencia.backend.infrastructure.persistence.entities.NotificacionEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataNotificacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaNotificacionRepository implements NotificacionRepository {

    private final SpringDataNotificacionRepository springDataRepository;

    @Override
    public List<Notificacion> findAll() {
        return springDataRepository.findAll().stream()
                .map(NotificacionEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Notificacion> findById(Integer id) {
        return springDataRepository.findById(id).map(NotificacionEntity::toDomain);
    }

    @Override
    public Notificacion save(Notificacion notificacion) {
        NotificacionEntity entity = NotificacionEntity.fromDomain(notificacion);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Notificacion update(Integer id, Notificacion notificacion) {
        NotificacionEntity entity = NotificacionEntity.fromDomain(notificacion);
        entity.setIdNotificacion(id);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public void deleteById(Integer id) {
        springDataRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return springDataRepository.existsById(id);
    }
}