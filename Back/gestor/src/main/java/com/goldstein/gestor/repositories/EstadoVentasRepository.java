// Archivo: src/main/java/com/goldstein/gestor/repositories/EstadoVentasRepository.java
package com.goldstein.gestor.repositories;

import com.goldstein.gestor.models.EstadoVentas;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstadoVentasRepository extends JpaRepository<EstadoVentas, Long> {
    Optional<EstadoVentas> findByNombre(String nombre);
}