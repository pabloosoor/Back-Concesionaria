// Archivo: src/main/java/com/goldstein/gestor/services/impl/ClienteServiceImpl.java
package com.goldstein.gestor.services.impl;

import com.goldstein.gestor.dto.ClienteDTO;
import com.goldstein.gestor.dto.TelefonoClienteDTO;
import com.goldstein.gestor.exception.ResourceConflictException;
import com.goldstein.gestor.exception.ResourceNotFoundException;
import com.goldstein.gestor.mapper.ClienteMapper;
import com.goldstein.gestor.mapper.TelefonoClienteMapper;
import com.goldstein.gestor.models.Cliente;
import com.goldstein.gestor.models.TelefonoCliente;
import com.goldstein.gestor.repositories.ClienteRepository;
import com.goldstein.gestor.repositories.TelefonoClienteRepository;
import com.goldstein.gestor.services.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final TelefonoClienteRepository telefonoClienteRepository;
    private final ClienteMapper clienteMapper;
    private final TelefonoClienteMapper telefonoClienteMapper;

    @Override
    public ClienteDTO buscarPorDni(String dni) {
        log.info("Buscando cliente por DNI: {}", dni);
        Cliente cliente = clienteRepository.findByDni(dni) // Asumo que este método existe
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "DNI", dni));
        return clienteMapper.toDTO(cliente);
    }

    @Override
    @Transactional
    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
        log.info("Creando nuevo cliente: {}", clienteDTO.getEmail());

        // Validación de negocio: No duplicar DNI o Email
        // (Asumo que ClienteDTO trae el DNI)
        clienteRepository.findByDni(clienteDTO.getDni()).ifPresent(c -> {
            throw new ResourceConflictException("Ya existe un cliente con el DNI: " + c.getDni());
        });
        clienteRepository.findByEmail(clienteDTO.getEmail()).ifPresent(c -> {
            throw new ResourceConflictException("Ya existe un cliente con el Email: " + c.getEmail());
        });

        Cliente cliente = clienteMapper.toEntity(clienteDTO);
        Cliente clienteGuardado = clienteRepository.save(cliente);
        log.info("Cliente creado con ID: {}", clienteGuardado.getId());

        return clienteMapper.toDTO(clienteGuardado);
    }

    @Override
    @Transactional
    public ClienteDTO actualizarCliente(Long clienteId, ClienteDTO clienteDTO) {
        log.info("Actualizando cliente: {}", clienteId);

        Cliente clienteExistente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "id", clienteId));

        // Actualizar campos (ejemplo simple, se puede expandir)
        clienteExistente.setNombre(clienteDTO.getNombre());
        clienteExistente.setEmail(clienteDTO.getEmail());
        clienteExistente.setTelefono(clienteDTO.getTelefonoPrincipal());

        // No es necesario save(), @Transactional lo hace

        return clienteMapper.toDTO(clienteExistente);
    }

    @Override
    public List<TelefonoClienteDTO> getTelefonos(Long clienteId) {
        log.info("Obteniendo teléfonos para cliente: {}", clienteId);

        // Verificamos que el cliente exista
        if (!clienteRepository.existsById(clienteId)) {
            throw new ResourceNotFoundException("Cliente", "id", clienteId);
        }

        // Asumo que TelefonoClienteRepository no tiene un findByClienteId,
        // así que lo obtenemos desde el Cliente
        Cliente cliente = clienteRepository.findById(clienteId).get(); // Ya sabemos que existe

        return cliente.getTelefonos().stream()
                .map(telefonoClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TelefonoClienteDTO agregarTelefono(Long clienteId, TelefonoClienteDTO telefonoDTO) {
        log.info("Agregando teléfono al cliente: {}", clienteId);

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "id", clienteId));

        TelefonoCliente nuevoTelefono = telefonoClienteMapper.toEntity(telefonoDTO);
        nuevoTelefono.setCliente(cliente); // ¡Asigna la relación!

        TelefonoCliente telefonoGuardado = telefonoClienteRepository.save(nuevoTelefono);
        log.info("Teléfono creado con ID: {}", telefonoGuardado.getId());

        return telefonoClienteMapper.toDTO(telefonoGuardado);
    }

    @Override
    @Transactional
    public TelefonoClienteDTO actualizarTelefono(Long telefonoId, TelefonoClienteDTO telefonoDTO) {
        log.info("Actualizando teléfono: {}", telefonoId);

        TelefonoCliente telefonoExistente = telefonoClienteRepository.findById(telefonoId)
                .orElseThrow(() -> new ResourceNotFoundException("Telefono", "id", telefonoId));

        telefonoExistente.setTelefono(telefonoDTO.getTelefono());
        telefonoExistente.setTipoTelefono(telefonoDTO.getTipoTelefono());

        return telefonoClienteMapper.toDTO(telefonoExistente);
    }

    @Override
    @Transactional
    public void eliminarTelefono(Long telefonoId) {
        log.warn("Eliminando teléfono: {}", telefonoId);

        if (!telefonoClienteRepository.existsById(telefonoId)) {
            throw new ResourceNotFoundException("Telefono", "id", telefonoId);
        }

        telefonoClienteRepository.deleteById(telefonoId);
        log.info("Teléfono eliminado con ID: {}", telefonoId);
    }
}