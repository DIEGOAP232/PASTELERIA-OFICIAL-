package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.CategoriaProductoRepository;
import com.esencia.backend.domain.model.CategoriaProducto;
import com.esencia.backend.infrastructure.persistence.entities.CategoriaProductoEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataCategoriaProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaCategoriaProductoRepository implements CategoriaProductoRepository {

    private final SpringDataCategoriaProductoRepository springDataRepository;

    @Override
    public List<CategoriaProducto> findAll() {
        return springDataRepository.findAll().stream()
                .map(CategoriaProductoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CategoriaProducto> findById(Integer id) {
        return springDataRepository.findById(id).map(CategoriaProductoEntity::toDomain);
    }

    @Override
    public CategoriaProducto save(CategoriaProducto categoria) {
        CategoriaProductoEntity entity = CategoriaProductoEntity.fromDomain(categoria);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public CategoriaProducto update(Integer id, CategoriaProducto categoria) {
        CategoriaProductoEntity entity = CategoriaProductoEntity.fromDomain(categoria);
        entity.setIdCategoria(id);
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