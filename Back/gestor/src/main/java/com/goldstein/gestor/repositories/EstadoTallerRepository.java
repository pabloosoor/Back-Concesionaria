// Archivo: src/main/java/com/goldstein/gestor/repositories/EstadoTallerRepository.java
package com.goldstein.gestor.repositories;

import com.goldstein.gestor.models.EstadoTaller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstadoTallerRepository extends JpaRepository<EstadoTaller, Long> {
    // Necesario para asignar estados por defecto al crear vehículos
    Optional<EstadoTaller> findByNombre(String nombre);
}