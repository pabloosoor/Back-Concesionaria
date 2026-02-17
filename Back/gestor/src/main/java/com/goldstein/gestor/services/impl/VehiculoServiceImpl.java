// Archivo: src/main/java/com/goldstein/gestor/services/impl/VehiculoServiceImpl.java
package com.goldstein.gestor.services.impl;

// --- Imports de DTOs ---
import com.goldstein.gestor.dto.IngresoManualRequestDTO;
import com.goldstein.gestor.dto.IngresoManualResponseDTO;
import com.goldstein.gestor.dto.ResumenVehiculoDTO;
import com.goldstein.gestor.dto.UpdateEstadoVehiculoDTO;
import com.goldstein.gestor.dto.VehiculoDTO;
// --- Imports de Enums ---
import com.goldstein.gestor.enums.TipoPlanilla;
// --- Imports de Excepciones ---
import com.goldstein.gestor.exception.ResourceConflictException;
import com.goldstein.gestor.exception.ResourceNotFoundException;
// --- Imports de Mappers ---
import com.goldstein.gestor.mapper.EntradaMapper;
import com.goldstein.gestor.mapper.PlanillaChaperiaMapper;
import com.goldstein.gestor.mapper.PlanillaIngresoMapper;
import com.goldstein.gestor.mapper.PlanillaObservacionesMapper;
import com.goldstein.gestor.mapper.PlanillaVehiculoMapper;
import com.goldstein.gestor.mapper.VehiculoMapper;
// --- Imports de Modelos (Entidades) ---
import com.goldstein.gestor.models.Cliente;
import com.goldstein.gestor.models.Entrada;
import com.goldstein.gestor.models.EstadoTaller;
import com.goldstein.gestor.models.EstadoVentas;
import com.goldstein.gestor.models.PlanillaChaperia;
import com.goldstein.gestor.models.PlanillaIngreso;
import com.goldstein.gestor.models.PlanillaObservaciones;
import com.goldstein.gestor.models.PlanillaVehiculo;
import com.goldstein.gestor.models.Vehiculo;
// --- Imports de Repositorios ---
import com.goldstein.gestor.repositories.ClienteRepository;
import com.goldstein.gestor.repositories.EntradaRepository;
import com.goldstein.gestor.repositories.EstadoTallerRepository;
import com.goldstein.gestor.repositories.EstadoVentasRepository;
import com.goldstein.gestor.repositories.PlanillaChaperiaRepository;
import com.goldstein.gestor.repositories.PlanillaIngresoRepository;
import com.goldstein.gestor.repositories.PlanillaObservacionesRepository;
import com.goldstein.gestor.repositories.PlanillaVehiculoRepository;
import com.goldstein.gestor.repositories.VehiculoRepository;
// import com.goldstein.gestor.repository.projection.VehiculoConConteo; // Descomentar cuando exista
// --- Imports de Servicios ---
import com.goldstein.gestor.services.VehiculoService;
// --- Imports de Spring y Lombok ---
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
// --- Imports de Java Util ---
import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@Service
@RequiredArgsConstructor // Inyecta todos los 'final'
@Transactional(readOnly = true) // Transacciones de solo lectura por defecto
public class VehiculoServiceImpl implements VehiculoService {

    // --- Repositorios ---
    private final VehiculoRepository vehiculoRepository;
    private final EstadoTallerRepository estadoTallerRepository;
    private final EstadoVentasRepository estadoVentasRepository;
    private final EntradaRepository entradaRepository;
    private final PlanillaIngresoRepository planillaIngresoRepository;
    private final PlanillaVehiculoRepository planillaVehiculoRepository; // Repo base
    private final PlanillaChaperiaRepository planillaChaperiaRepository;
    private final PlanillaObservacionesRepository planillaObservacionesRepository;
    private final ClienteRepository clienteRepository;

    // --- Mappers ---
    private final VehiculoMapper vehiculoMapper;
    private final EntradaMapper entradaMapper;
    private final PlanillaIngresoMapper planillaIngresoMapper;
    private final PlanillaVehiculoMapper planillaVehiculoMapper; // Mapper base
    private final PlanillaChaperiaMapper planillaChaperiaMapper;
    private final PlanillaObservacionesMapper planillaObservacionesMapper;


    @Override
    public Page<VehiculoDTO> buscarVehiculos(
            String modelo, String estadoTaller, String estadoVentas,
            Boolean conPlanillas, Pageable pageable) {

        log.info("Buscando vehículos con filtros");

        // TODO: Mapear 'Sort' de Spring a 'p_order'
        String order = "recent";

        // TODO: Combinar filtros
        String statesFilter = estadoTaller;
        String searchFilter = modelo;

        // --- SIMULACIÓN (hasta que esté la función nativa) ---
        log.warn("Usando simulación de búsqueda (findAll). Implementar 'searchVehiculosNativo' para rendimiento.");
        Page<Vehiculo> pagina = vehiculoRepository.findAll(pageable);
        List<VehiculoDTO> dtosSimulados = pagina.getContent().stream()
                .map(vehiculoMapper::toDTO)
                .collect(Collectors.toList());
        return new PageImpl<>(dtosSimulados, pageable, pagina.getTotalElements());
        // --- FIN SIMULACIÓN ---

        /*
        // --- CÓDIGO REAL (con función nativa) ---
        List<VehiculoConConteo> resultados = vehiculoRepository.searchVehiculosNativo(...);
        long totalCount = ...;
        List<VehiculoDTO> dtos = ...;
        return new PageImpl<>(dtos, pageable, totalCount);
        */
    }

    @Override
    public VehiculoDTO obtenerVehiculoPorId(Long vehiculoId) {
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", "id", vehiculoId));
        return vehiculoMapper.toDTO(vehiculo);
    }

    @Override
    @Transactional // Sobrescribe a readOnly=true
    public VehiculoDTO crearVehiculo(VehiculoDTO vehiculoDTO) {
        log.info("Creando nuevo vehículo con patente: {}", vehiculoDTO.getPatente());

        // Validación de negocio: No duplicar Patente
        vehiculoRepository.findByPatente(vehiculoDTO.getPatente()).ifPresent(v -> {
            throw new ResourceConflictException("Ya existe un vehículo con la patente: " + v.getPatente());
        });

        Vehiculo vehiculo = vehiculoMapper.toEntity(vehiculoDTO);

        // Asignar Cliente
        if (vehiculoDTO.getClienteId() == null) {
            throw new IllegalArgumentException("El campo 'clienteId' es obligatorio para crear un vehículo.");
        }
        Cliente cliente = clienteRepository.findById(vehiculoDTO.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "id", vehiculoDTO.getClienteId()));
        vehiculo.setCliente(cliente);

        // Asignar estados por defecto
        EstadoTaller estadoTallerDefecto = estadoTallerRepository.findByNombre("INGRESADO")
                .orElseThrow(() -> new ResourceNotFoundException("EstadoTaller base 'INGRESADO' no encontrado. Asegúrese que exista en la BD."));
        vehiculo.setEstadoTaller(estadoTallerDefecto);

        EstadoVentas estadoVentasDefecto = estadoVentasRepository.findByNombre("NO_DISPONIBLE")
                .orElseThrow(() -> new ResourceNotFoundException("EstadoVentas base 'NO_DISPONIBLE' no encontrado. Asegúrese que exista en la BD."));
        vehiculo.setEstadoVentas(estadoVentasDefecto);

        Vehiculo vehiculoGuardado = vehiculoRepository.save(vehiculo);
        log.info("Vehículo creado con ID: {}", vehiculoGuardado.getId());

        return vehiculoMapper.toDTO(vehiculoGuardado);
    }

    @Override
    public ResumenVehiculoDTO obtenerResumenVehiculo(Long vehiculoId) {
        log.info("Obteniendo resumen para vehículo: {}", vehiculoId);
        // TODO: Llamar a la función de Postgres 'get_resumen_vehiculo(vehiculoId)'

        // Simulación:
        log.warn("Usando simulación de 'obtenerResumenVehiculo' para Vehiculo ID: {}", vehiculoId);
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", "id", vehiculoId));

        return ResumenVehiculoDTO.builder()
                .estadoTaller(vehiculo.getEstadoTaller().getNombre())
                .estadoVentas(vehiculo.getEstadoVentas().getNombre())
                .observacionesAbiertas(2) // Valor simulado
                .danosChaperia(5) // Valor simulado
                .porcentajeVerificacion(75) // Valor simulado
                .build();
    }

    @Override
    @Transactional // Sobrescribe a readOnly=true
    public VehiculoDTO actualizarEstadoVehiculo(Long vehiculoId, UpdateEstadoVehiculoDTO dto) {
        log.info("Actualizando estado de vehículo: {}", vehiculoId);

        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", "id", vehiculoId));

        if (dto.getEstadoTallerId() != null) {
            EstadoTaller nuevoEstado = estadoTallerRepository.findById(dto.getEstadoTallerId())
                    .orElseThrow(() -> new ResourceNotFoundException("EstadoTaller", "id", dto.getEstadoTallerId()));
            vehiculo.setEstadoTaller(nuevoEstado);
            log.info("Vehículo {} -> Nuevo Estado Taller: {}", vehiculoId, nuevoEstado.getNombre());
        }

        if (dto.getEstadoVentasId() != null) {
            EstadoVentas nuevoEstado = estadoVentasRepository.findById(dto.getEstadoVentasId())
                    .orElseThrow(() -> new ResourceNotFoundException("EstadoVentas", "id", dto.getEstadoVentasId()));
            vehiculo.setEstadoVentas(nuevoEstado);
            log.info("Vehículo {} -> Nuevo Estado Ventas: {}", vehiculoId, nuevoEstado.getNombre());
        }

        // Devolvemos el DTO del vehiculo guardado (JPA actualiza la entidad en memoria)
        return vehiculoMapper.toDTO(vehiculo);
    }

    @Override
    @Transactional // ¡La transacción más importante!
    public IngresoManualResponseDTO realizarIngresoCompleto(Long vehiculoId, IngresoManualRequestDTO ingresoDTO) {
        log.info("Iniciando ingreso manual completo para vehículo: {}", vehiculoId);

        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", "id", vehiculoId));

        // --- Lógica de "Entrada Activa": Cierra entradas anteriores ---
        vehiculo.getEntradas().stream()
                .filter(Entrada::isActiva) // Busca la(s) activa(s)
                .forEach(entradaVieja -> {
                    log.warn("Cerrando entrada activa anterior (ID: {}) para Vehículo ID: {}", entradaVieja.getId(), vehiculoId);
                    entradaVieja.setActiva(false);
                    // entradaRepository.save(entradaVieja); // No es necesario con @Transactional
                });
        // -----------------------------------------------------------

        // 1. Crear la NUEVA Entrada
        Entrada entrada = entradaMapper.toEntity(ingresoDTO.getEntrada());
        entrada.setVehiculo(vehiculo);
        entrada.setActiva(true); // Esta es la nueva entrada activa
        Entrada entradaGuardada = entradaRepository.save(entrada);
        log.info("Entrada creada con ID: {} para Vehículo {}", entradaGuardada.getId(), vehiculoId);

        // 2. Crear Planilla Ingreso y asociarla a la Entrada
        PlanillaIngreso pIngreso = planillaIngresoMapper.toEntity(ingresoDTO.getPlanillaIngreso());
        pIngreso.setEntrada(entradaGuardada); // <-- ASIGNADO A ENTRADA
        pIngreso.setTipoPlanilla(TipoPlanilla.INGRESO);
        PlanillaIngreso pIngresoGuardada = planillaIngresoRepository.save(pIngreso);
        log.info("Planilla Ingreso creada con ID: {}", pIngresoGuardada.getId());

        // 3. Crear Planilla Vehículo (Checklist) y asociarla a la Entrada
        PlanillaVehiculo pVehiculo = planillaVehiculoMapper.toEntityBase(ingresoDTO.getPlanillaVehiculo());
        pVehiculo.setEntrada(entradaGuardada); // <-- ASIGNADO A ENTRADA
        pVehiculo.setTipoPlanilla(TipoPlanilla.VEHICULO);
        PlanillaVehiculo pVehiculoGuardada = planillaVehiculoRepository.save(pVehiculo);
        log.info("Planilla Vehículo creada con ID: {}", pVehiculoGuardada.getId());

        // 4. Crear Planilla Chapería y asociarla a la Entrada
        PlanillaChaperia pChaperia = planillaChaperiaMapper.toEntity(ingresoDTO.getPlanillaChaperia());
        pChaperia.setEntrada(entradaGuardada); // <-- ASIGNADO A ENTRADA
        pChaperia.setTipoPlanilla(TipoPlanilla.CHAPERIA);
        PlanillaChaperia pChaperiaGuardada = planillaChaperiaRepository.save(pChaperia);
        log.info("Planilla Chapería creada con ID: {}", pChaperiaGuardada.getId());

        // 5. Crear Planilla Observaciones (Opcional) y asociarla a la Entrada
        Long pObsId = null;
        if (ingresoDTO.getPlanillaObservaciones() != null) {
            PlanillaObservaciones pObs = planillaObservacionesMapper.toEntity(ingresoDTO.getPlanillaObservaciones());
            pObs.setEntrada(entradaGuardada); // <-- ASIGNADO A ENTRADA
            pObs.setTipoPlanilla(TipoPlanilla.OBSERVACIONES);
            PlanillaObservaciones pObsGuardada = planillaObservacionesRepository.save(pObs);
            pObsId = pObsGuardada.getId();
            log.info("Planilla Observaciones creada con ID: {}", pObsId);
        }

        // Si algo falla, @Transactional hará rollback de todo
        log.info("Ingreso manual completado exitosamente para vehículo: {}", vehiculoId);

        return IngresoManualResponseDTO.builder()
                .entradaId(entradaGuardada.getId())
                .planillaIngresoId(pIngresoGuardada.getId())
                .planillaVehiculoId(pVehiculoGuardada.getId())
                .planillaChaperiaId(pChaperiaGuardada.getId())
                .planillaObservacionesId(pObsId)
                .build();
    }
}