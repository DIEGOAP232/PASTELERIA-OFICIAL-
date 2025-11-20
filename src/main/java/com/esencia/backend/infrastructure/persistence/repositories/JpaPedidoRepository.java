package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.PedidoRepository;
import com.esencia.backend.domain.model.Pedido;
import com.esencia.backend.infrastructure.persistence.entities.PedidoEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaPedidoRepository implements PedidoRepository {

    private final SpringDataPedidoRepository springDataRepository;

    @Override
    public List<Pedido> findAll() {
        return springDataRepository.findAll().stream()
                .map(PedidoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pedido> findById(Integer id) {
        return springDataRepository.findById(id).map(PedidoEntity::toDomain);
    }

    @Override
    public Pedido save(Pedido pedido) {
        PedidoEntity entity = PedidoEntity.fromDomain(pedido);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Pedido update(Integer id, Pedido pedido) {
        PedidoEntity entity = PedidoEntity.fromDomain(pedido);
        entity.setIdPedido(id);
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