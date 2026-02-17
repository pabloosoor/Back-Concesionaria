// Archivo: src/main/java/com/goldstein/gestor/services/impl/EntradaServiceImpl.java
package com.goldstein.gestor.services.impl;

import com.goldstein.gestor.dto.EntradaDTO;
import com.goldstein.gestor.exception.ResourceNotFoundException;
import com.goldstein.gestor.mapper.EntradaMapper;
import com.goldstein.gestor.models.Entrada;
import com.goldstein.gestor.models.Vehiculo;
import com.goldstein.gestor.repositories.EntradaRepository;
import com.goldstein.gestor.repositories.VehiculoRepository;
import com.goldstein.gestor.services.EntradaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EntradaServiceImpl implements EntradaService {

    private final EntradaRepository entradaRepository;
    private final VehiculoRepository vehiculoRepository;
    private final EntradaMapper entradaMapper;

    @Override
    public List<EntradaDTO> getEntradasPorVehiculo(Long vehiculoId, Boolean activa) {
        log.info("Buscando entradas para vehículo ID: {}, filtro activa={}", vehiculoId, activa);

        // 1. Buscamos el vehículo
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", "id", vehiculoId));

        // 2. Obtenemos su historial de entradas (OneToMany)
        List<Entrada> historialEntradas = vehiculo.getEntradas();
        Stream<Entrada> streamEntradas = historialEntradas.stream();

        // 3. (Opcional) Filtramos si el flag 'activa' está presente
        if (activa != null && activa) {
            log.info("Filtrando solo entradas activas.");
            streamEntradas = streamEntradas.filter(Entrada::isActiva);
            // NOTA: Esto requiere el campo 'boolean activa' en tu Entidad Entrada
        }

        return streamEntradas
                .map(entradaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public EntradaDTO actualizarEntrada(Long entradaId, Map<String, Object> updates) {
        log.info("Actualizando parcialmente entrada ID: {}", entradaId);

        Entrada entrada = entradaRepository.findById(entradaId)
                .orElseThrow(() -> new ResourceNotFoundException("Entrada", "id", entradaId));

        // Lógica de actualización parcial (PATCH)
        if (updates.containsKey("descripcion")) {
            String nuevaDescripcion = Objects.toString(updates.get("descripcion"), null);
            entrada.setDescripcion(nuevaDescripcion);
            log.info("Entrada ID: {} -> Nueva descripción aplicada.", entradaId);
        }

        // (Aquí podrías agregar lógica para marcar una entrada como 'activa' o 'cerrada')
        if (updates.containsKey("activa")) {
            boolean esActiva = (Boolean) updates.get("activa");
            entrada.setActiva(esActiva);
            log.info("Entrada ID: {} -> Estado 'activa' seteado a: {}", entradaId, esActiva);
        }

        // @Transactional se encarga de guardar
        return entradaMapper.toDTO(entrada);
    }
}