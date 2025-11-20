package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.UsuarioCreateDTO;
import com.esencia.backend.domain.dto.UsuarioUpdateDTO;
import com.esencia.backend.domain.model.Usuario;
import com.esencia.backend.domain.repository.UsuarioRepository;
import com.esencia.backend.domain.repository.RolRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    @Transactional(readOnly = true)
    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Usuario getUsuarioById(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }
    
    public Usuario createUsuario(UsuarioCreateDTO createDto) {
        if (!rolRepository.existsById(createDto.getRolId())) {
            throw new RuntimeException("Rol no encontrado con ID: " + createDto.getRolId());
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(createDto.getNombre());
        usuario.setApellido(createDto.getApellido());
        usuario.setEmail(createDto.getEmail());
        usuario.setContrasena(createDto.getContrasena()); // <-- Sin encriptar
        usuario.setTelefono(createDto.getTelefono());
        usuario.setDireccion(createDto.getDireccion());
        usuario.setRol(rolRepository.findById(createDto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con ID: " + createDto.getRolId())));

        return usuarioRepository.save(usuario);
    }

    public Usuario updateUsuario(Integer id, UsuarioUpdateDTO updateDto) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }

        if (updateDto.getRolId() != null && !rolRepository.existsById(updateDto.getRolId())) {
            throw new RuntimeException("Rol no encontrado con ID: " + updateDto.getRolId());
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(updateDto.getNombre());
        usuario.setApellido(updateDto.getApellido());
        usuario.setEmail(updateDto.getEmail());
        usuario.setTelefono(updateDto.getTelefono());
        usuario.setDireccion(updateDto.getDireccion());
        usuario.setRol(rolRepository.findById(updateDto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con ID: " + updateDto.getRolId())));

        return usuarioRepository.update(id, usuario);
    }

    public void deleteUsuario(Integer id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }

        usuarioRepository.deleteById(id);
    }
}