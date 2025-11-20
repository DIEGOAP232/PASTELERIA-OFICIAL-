package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.DetallePersonalizacionRepository;
import com.esencia.backend.domain.model.DetallePersonalizacion;
import com.esencia.backend.infrastructure.persistence.entities.DetallePersonalizacionEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataDetallePersonalizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaDetallePersonalizacionRepository implements DetallePersonalizacionRepository {

    private final SpringDataDetallePersonalizacionRepository springDataRepository;

    @Override
    public List<DetallePersonalizacion> findAll() {
        return springDataRepository.findAll().stream()
                .map(DetallePersonalizacionEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<DetallePersonalizacion> findById(Integer id) {
        return springDataRepository.findById(id).map(DetallePersonalizacionEntity::toDomain);
    }

    @Override
    public DetallePersonalizacion save(DetallePersonalizacion detalle) {
        DetallePersonalizacionEntity entity = DetallePersonalizacionEntity.fromDomain(detalle);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public DetallePersonalizacion update(Integer id, DetallePersonalizacion detalle) {
        DetallePersonalizacionEntity entity = DetallePersonalizacionEntity.fromDomain(detalle);
        entity.setIdDetallePers(id);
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