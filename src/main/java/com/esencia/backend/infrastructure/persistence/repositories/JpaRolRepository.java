package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.RolRepository;
import com.esencia.backend.domain.model.Rol;
import com.esencia.backend.infrastructure.persistence.entities.RolEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataRolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaRolRepository implements RolRepository {

    private final SpringDataRolRepository springDataRepository;

    @Override
    public List<Rol> findAll() {
        return springDataRepository.findAll().stream()
                .map(RolEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Rol> findById(Integer id) {
        return springDataRepository.findById(id).map(RolEntity::toDomain);
    }

    @Override
    public boolean existsById(Integer id) {
        return springDataRepository.existsById(id);
    }
}