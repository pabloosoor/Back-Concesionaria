// Archivo: src/main/java/com/goldstein/gestor/services/ClienteService.java
package com.goldstein.gestor.services;

import com.goldstein.gestor.dto.ClienteDTO;
import com.goldstein.gestor.dto.TelefonoClienteDTO;
import com.goldstein.gestor.exception.ResourceConflictException;
import com.goldstein.gestor.exception.ResourceNotFoundException;

import java.util.List;

public interface ClienteService {

    /**
     * Busca un cliente por su DNI.
     *
     * @param dni DNI del cliente.
     * @return ClienteDTO encontrado.
     * @throws ResourceNotFoundException si el DNI no existe.
     */
    ClienteDTO buscarPorDni(String dni);

    /**
     * Crea un nuevo cliente.
     *
     * @param clienteDTO Datos del cliente.
     * @return ClienteDTO guardado.
     * @throws ResourceConflictException si el DNI o Email ya existen.
     */
    ClienteDTO crearCliente(ClienteDTO clienteDTO);

    /**
     * Actualiza un cliente existente.
     *
     * @param clienteId ID del cliente a actualizar.
     * @param clienteDTO Datos nuevos.
     * @return ClienteDTO actualizado.
     */
    ClienteDTO actualizarCliente(Long clienteId, ClienteDTO clienteDTO);

    /**
     * Obtiene todos los teléfonos asociados a un cliente.
     *
     * @param clienteId ID del cliente.
     * @return Lista de TelefonoClienteDTO.
     */
    List<TelefonoClienteDTO> getTelefonos(Long clienteId);

    /**
     * Agrega un nuevo teléfono a un cliente.
     *
     * @param clienteId ID del cliente.
     * @param telefonoDTO Datos del nuevo teléfono.
     * @return TelefonoClienteDTO guardado.
     */
    TelefonoClienteDTO agregarTelefono(Long clienteId, TelefonoClienteDTO telefonoDTO);

    /**
     * Actualiza un teléfono existente.
     *
     * @param telefonoId ID del teléfono a actualizar.
     * @param telefonoDTO Datos nuevos del teléfono.
     * @return TelefonoClienteDTO actualizado.
     */
    TelefonoClienteDTO actualizarTelefono(Long telefonoId, TelefonoClienteDTO telefonoDTO);

    /**
     * Elimina un teléfono.
     *
     * @param telefonoId ID del teléfono a eliminar.
     */
    void eliminarTelefono(Long telefonoId);
}