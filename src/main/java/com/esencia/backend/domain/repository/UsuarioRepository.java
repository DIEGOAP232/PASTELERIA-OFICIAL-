package com.esencia.backend.domain.repository;

import java.util.List;
import java.util.Optional;
import com.esencia.backend.domain.model.Usuario;

public interface UsuarioRepository {
    List<Usuario> findAll();
    Optional<Usuario> findById(Integer id);
    Optional<Usuario> findByEmail(String email);
    Usuario save(Usuario usuario);
    Usuario update(Integer id, Usuario usuario);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}