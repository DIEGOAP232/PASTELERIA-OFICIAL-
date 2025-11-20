package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.UsuarioRepository;
import com.esencia.backend.domain.model.Usuario;
import com.esencia.backend.infrastructure.persistence.entities.UsuarioEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaUsuarioRepository implements UsuarioRepository {

    private final SpringDataUsuarioRepository springDataRepository;

    @Override
    public List<Usuario> findAll() {
        return springDataRepository.findAll().stream()
                .map(UsuarioEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Usuario> findById(Integer id) {
        return springDataRepository.findById(id).map(UsuarioEntity::toDomain);
    }
    @Override
    public Optional<Usuario> findByEmail(String email) {
        return springDataRepository.findByEmail(email).map(UsuarioEntity::toDomain); // <-- Agregar
    }
    @Override
    public Usuario save(Usuario usuario) {
        UsuarioEntity entity = UsuarioEntity.fromDomain(usuario);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Usuario update(Integer id, Usuario usuario) {
        UsuarioEntity entity = UsuarioEntity.fromDomain(usuario);
        entity.setIdUsuario(id);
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