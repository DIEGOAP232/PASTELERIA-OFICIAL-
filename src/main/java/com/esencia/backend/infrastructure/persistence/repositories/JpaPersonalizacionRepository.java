package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.PersonalizacionRepository;
import com.esencia.backend.domain.model.Personalizacion;
import com.esencia.backend.infrastructure.persistence.entities.PersonalizacionEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataPersonalizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaPersonalizacionRepository implements PersonalizacionRepository {

    private final SpringDataPersonalizacionRepository springDataRepository;

    @Override
    public List<Personalizacion> findAll() {
        return springDataRepository.findAll().stream()
                .map(PersonalizacionEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Personalizacion> findById(Integer id) {
        return springDataRepository.findById(id).map(PersonalizacionEntity::toDomain);
    }

    @Override
    public Personalizacion save(Personalizacion personalizacion) {
        PersonalizacionEntity entity = PersonalizacionEntity.fromDomain(personalizacion);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Personalizacion update(Integer id, Personalizacion personalizacion) {
        PersonalizacionEntity entity = PersonalizacionEntity.fromDomain(personalizacion);
        entity.setIdPersonalizacion(id);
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