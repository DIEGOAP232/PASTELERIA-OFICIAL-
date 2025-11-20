package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.DetallePedidoRepository;
import com.esencia.backend.domain.model.DetallePedido;
import com.esencia.backend.infrastructure.persistence.entities.DetallePedidoEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataDetallePedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaDetallePedidoRepository implements DetallePedidoRepository {

    private final SpringDataDetallePedidoRepository springDataRepository;

    @Override
    public List<DetallePedido> findAll() {
        return springDataRepository.findAll().stream()
                .map(DetallePedidoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<DetallePedido> findById(Integer id) {
        return springDataRepository.findById(id).map(DetallePedidoEntity::toDomain);
    }

    @Override
    public DetallePedido save(DetallePedido detalle) {
        DetallePedidoEntity entity = DetallePedidoEntity.fromDomain(detalle);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public DetallePedido update(Integer id, DetallePedido detalle) {
        DetallePedidoEntity entity = DetallePedidoEntity.fromDomain(detalle);
        entity.setIdDetalle(id);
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