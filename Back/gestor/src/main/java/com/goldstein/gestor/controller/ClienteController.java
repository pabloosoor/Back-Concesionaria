// Archivo: src/main/java/com/goldstein/gestor/controller/ClienteController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.ClienteDTO;
import com.goldstein.gestor.dto.TelefonoClienteDTO;
import com.goldstein.gestor.services.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ClienteController {

    private final ClienteService clienteService;

    // CLIENTES

    @GetMapping("/clientes")
    public ResponseEntity<ClienteDTO> buscarClientePorDni(@RequestParam String dni) {
        log.info("Buscando cliente por DNI: {}", dni);
        return ResponseUtil.ok(clienteService.buscarPorDni(dni));
    }

    @PostMapping("/clientes")
    public ResponseEntity<ClienteDTO> crearCliente(@Valid @RequestBody ClienteDTO clienteDTO) {
        log.info("Creando nuevo cliente: {}", clienteDTO);
        ClienteDTO creado = clienteService.crearCliente(clienteDTO);
        return ResponseUtil.buildCreatedResponse(creado.getId(), creado);
    }

    @PutMapping("/clientes/{clienteId}")
    public ResponseEntity<ClienteDTO> actualizarCliente(
            @PathVariable Long clienteId,
            @Valid @RequestBody ClienteDTO clienteDTO) {
        log.info("Actualizando cliente {}", clienteId);
        return ResponseUtil.ok(clienteService.actualizarCliente(clienteId, clienteDTO));
    }

    // TELEFONOS

    @GetMapping("/clientes/{clienteId}/telefonos")
    public ResponseEntity<List<TelefonoClienteDTO>> getTelefonosDeCliente(@PathVariable Long clienteId) {
        log.info("Obteniendo teléfonos del cliente {}", clienteId);
        return ResponseUtil.ok(clienteService.getTelefonos(clienteId));
    }

    @PostMapping("/clientes/{clienteId}/telefonos")
    public ResponseEntity<TelefonoClienteDTO> agregarTelefono(
            @PathVariable Long clienteId,
            @Valid @RequestBody TelefonoClienteDTO telefonoDTO) {
        log.info("Agregando teléfono al cliente {}", clienteId);
        TelefonoClienteDTO creado = clienteService.agregarTelefono(clienteId, telefonoDTO);
        return ResponseUtil.buildCreatedResponse("/api/telefonos", creado.getId(), creado);
    }

    @PutMapping("/telefonos/{telefonoId}")
    public ResponseEntity<TelefonoClienteDTO> actualizarTelefono(
            @PathVariable Long telefonoId,
            @Valid @RequestBody TelefonoClienteDTO telefonoDTO) {
        log.info("Actualizando teléfono {}", telefonoId);
        return ResponseUtil.ok(clienteService.actualizarTelefono(telefonoId, telefonoDTO));
    }

    @DeleteMapping("/telefonos/{telefonoId}")
    public ResponseEntity<Map<String, String>> eliminarTelefono(@PathVariable Long telefonoId) {
        log.info("Eliminando teléfono {}", telefonoId);
        clienteService.eliminarTelefono(telefonoId);
        return ResponseUtil.message(HttpStatus.OK, "Teléfono eliminado correctamente.");
    }
}