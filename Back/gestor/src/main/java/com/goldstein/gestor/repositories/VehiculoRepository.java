// Archivo: src/main/java/com/goldstein/gestor/repositories/VehiculoRepository.java
package com.goldstein.gestor.repositories;

import com.goldstein.gestor.models.Vehiculo;
// import com.goldstein.gestor.repository.projection.VehiculoConConteo; // Para la búsqueda nativa
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // Para la búsqueda nativa
import org.springframework.data.repository.query.Param; // Para la búsqueda nativa
import org.springframework.stereotype.Repository;

import java.util.List; // Para la búsqueda nativa
import java.util.Optional; // Para findByPatente

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    /**
     * ✅ MÉTODO AGREGADO: Necesario para validar patentes duplicadas.
     */
    Optional<Vehiculo> findByPatente(String patente);

    /**
     * 🚧 MÉTODO PENDIENTE: Para llamar a la función nativa de Postgres.
     * (Descomentar y ajustar cuando la función esté lista).
     */
    /*
    @Query(value = "SELECT * FROM public.search_vehiculos(" +
                   "  :states, :dateFrom, :dateTo, :search, :order, :limit, :offset " +
                   ")",
           nativeQuery = true)
    List<VehiculoConConteo> searchVehiculosNativo(
            @Param("states") String states,
            @Param("dateFrom") java.sql.Date dateFrom,
            @Param("dateTo") java.sql.Date dateTo,
            @Param("search") String search,
            @Param("order") String order,
            @Param("limit") int limit,
            @Param("offset") int offset
    );
    */
}