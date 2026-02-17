package com.goldstein.gestor.repositories;

import com.goldstein.gestor.enums.TipoPlanilla;
import com.goldstein.gestor.models.PlanillaVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlanillaVehiculoRepository extends JpaRepository<PlanillaVehiculo, Long> {
    List<PlanillaVehiculo> findByVehiculoId(Long vehiculoId);
    List<PlanillaVehiculo> findByVehiculoIdAndTipoPlanilla(Long vehiculoId, TipoPlanilla tipoPlanilla);
}

