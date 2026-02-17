package com.goldstein.gestor.repositories;

import com.goldstein.gestor.models.ListaVerificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ListaVerificacionRepository extends JpaRepository<ListaVerificacion, Long> {
}
