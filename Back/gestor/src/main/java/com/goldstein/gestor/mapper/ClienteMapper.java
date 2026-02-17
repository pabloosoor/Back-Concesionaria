// Archivo: com/goldstein/gestor/mapper/ClienteMapper.java
package com.goldstein.gestor.mapper;

import org.springframework.stereotype.Component;
import java.util.stream.Collectors;
import com.goldstein.gestor.models.Cliente;
import com.goldstein.gestor.dto.ClienteDTO;

@Component
public class ClienteMapper {

    private final TelefonoClienteMapper telefonoMapper = new TelefonoClienteMapper();

    public ClienteDTO toDTO(Cliente cliente) {
        if (cliente == null) return null;

        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setEmail(cliente.getEmail());
        dto.setTelefonoPrincipal(cliente.getTelefono()); // <-- Campo String principal

        // Mapea la LISTA 'telefonos'
        if (cliente.getTelefonos() != null) { // <-- CORREGIDO a 'getTelefonos()'
            dto.setTelefonos(cliente.getTelefonos() // <-- CORREGIDO a 'getTelefonos()'
                    .stream()
                    .map(telefonoMapper::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;

        Cliente cliente = new Cliente();
        cliente.setId(dto.getId());
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefonoPrincipal()); // <-- Campo String principal

        // Mapea la LISTA 'telefonos'
        if (dto.getTelefonos() != null) {
            cliente.setTelefonos(dto.getTelefonos() // <-- CORREGIDO a 'setTelefonos()'
                    .stream()
                    .map(telefonoMapper::toEntity)
                    .peek(tel -> tel.setCliente(cliente)) // Asigna la relación inversa
                    .collect(Collectors.toList()));
        }

        return cliente;
    }
}