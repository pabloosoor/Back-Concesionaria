package com.goldstein.gestor.repositories;

import com.goldstein.gestor.models.TelefonoCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefonoClienteRepository extends JpaRepository<TelefonoCliente, Long> {
}
