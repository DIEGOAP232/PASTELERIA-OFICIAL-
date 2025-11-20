package com.esencia.backend.infrastructure.persistence.repositories;

import com.esencia.backend.domain.repository.ProductoRepository;
import com.esencia.backend.domain.model.Producto;
import com.esencia.backend.infrastructure.persistence.entities.ProductoEntity;
import com.esencia.backend.infrastructure.persistence.repositories.SpringDataProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaProductoRepository implements ProductoRepository {

    private final SpringDataProductoRepository springDataRepository;

    @Override
    public List<Producto> findAll() {
        return springDataRepository.findAll().stream()
                .map(ProductoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Producto> findById(Integer id) {
        return springDataRepository.findById(id).map(ProductoEntity::toDomain);
    }

    @Override
    public Producto save(Producto producto) {
        ProductoEntity entity = ProductoEntity.fromDomain(producto);
        return springDataRepository.save(entity).toDomain();
    }

    @Override
    public Producto update(Integer id, Producto producto) {
        ProductoEntity entity = ProductoEntity.fromDomain(producto);
        entity.setIdProducto(id);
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