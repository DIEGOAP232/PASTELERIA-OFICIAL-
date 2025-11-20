package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.ClienteRepository;
import com.esencia.backend.domain.model.Cliente;
import com.esencia.backend.infrastructure.persistence.entities.ClienteEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataClienteRepository; 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaClienteRepository implements ClienteRepository {

    private final SpringDataClienteRepository springDataRepository;

    @Override
    public List<Cliente> findAll() {
        return springDataRepository.findAll().stream()
                .map(ClienteEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return springDataRepository.findById(id).map(ClienteEntity::toDomain);
    }

    @Override
    public Optional<Cliente> findByCorreo(String correo) {
        return springDataRepository.findByCorreo(correo).map(ClienteEntity::toDomain);
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = ClienteEntity.fromDomain(cliente);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Cliente update(Long id, Cliente cliente) {
        ClienteEntity entity = ClienteEntity.fromDomain(cliente);
        entity.setIdCliente(id);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }
}