package com.esencia.backend.application.service;

import com.esencia.backend.domain.dto.ClienteCreateDTO;
import com.esencia.backend.domain.dto.ClienteUpdateDTO;
import com.esencia.backend.domain.model.Cliente;
import com.esencia.backend.domain.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Transactional(readOnly = true)
    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente getClienteById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    public Cliente createCliente(ClienteCreateDTO createDto) {
        if (clienteRepository.findByCorreo(createDto.getCorreo()).isPresent()) {
            throw new RuntimeException("Cliente ya existe con correo: " + createDto.getCorreo());
        }

        Cliente cliente = new Cliente();
        cliente.setCorreo(createDto.getCorreo());
        cliente.setDireccion(createDto.getDireccion());
        cliente.setNombre(createDto.getNombre());
        cliente.setTelefono(createDto.getTelefono());

        return clienteRepository.save(cliente);
    }

    public Cliente updateCliente(Long id, ClienteUpdateDTO updateDto) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado con ID: " + id);
        }

        Cliente cliente = new Cliente();
        cliente.setCorreo(updateDto.getCorreo());
        cliente.setDireccion(updateDto.getDireccion());
        cliente.setNombre(updateDto.getNombre());
        cliente.setTelefono(updateDto.getTelefono());

        return clienteRepository.update(id, cliente);
    }

    public void deleteCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado con ID: " + id);
        }

        clienteRepository.deleteById(id);
    }
}