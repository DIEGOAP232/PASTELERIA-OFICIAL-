package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.PagoRepository;
import com.esencia.backend.domain.model.Pago;
import com.esencia.backend.infrastructure.persistence.entities.PagoEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataPagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaPagoRepository implements PagoRepository {

    private final SpringDataPagoRepository springDataRepository;

    @Override
    public List<Pago> findAll() {
        return springDataRepository.findAll().stream()
                .map(PagoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pago> findById(Integer id) {
        return springDataRepository.findById(id).map(PagoEntity::toDomain);
    }

    @Override
    public Pago save(Pago pago) {
        PagoEntity entity = PagoEntity.fromDomain(pago);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Pago update(Integer id, Pago pago) {
        PagoEntity entity = PagoEntity.fromDomain(pago);
        entity.setIdPago(id);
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