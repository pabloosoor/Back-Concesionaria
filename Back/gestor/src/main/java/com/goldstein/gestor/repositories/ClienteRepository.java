// Archivo: src/main/java/com/goldstein/gestor/repositories/ClienteRepository.java
package com.goldstein.gestor.repositories;

import com.goldstein.gestor.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Opcional, pero muy recomendado (lo usamos en ClienteController)
    Optional<Cliente> findByDni(String dni);

    // Opcional, para validaciones
    Optional<Cliente> findByEmail(String email);
}