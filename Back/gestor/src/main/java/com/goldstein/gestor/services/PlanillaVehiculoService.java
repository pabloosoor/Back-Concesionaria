package com.goldstein.gestor.services;

import com.goldstein.gestor.dto.PlanillaVehiculoDTO;
import com.goldstein.gestor.mapper.PlanillaVehiculoMapper;
import com.goldstein.gestor.enums.TipoPlanilla;
import com.goldstein.gestor.repositories.PlanillaVehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlanillaVehiculoService {
    @Autowired
    private PlanillaVehiculoRepository planillaVehiculoRepository;
    @Autowired
    private PlanillaVehiculoMapper planillaVehiculoMapper;

    public List<PlanillaVehiculoDTO> obtenerPlanillasPorVehiculo(Long vehiculoId) {
        return planillaVehiculoRepository.findByVehiculoId(vehiculoId)
                .stream()
                .map(planillaVehiculoMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<PlanillaVehiculoDTO> obtenerPlanillasPorVehiculoYTipo(Long vehiculoId, TipoPlanilla tipo) {
        return planillaVehiculoRepository.findByVehiculoIdAndTipoPlanilla(vehiculoId, tipo)
                .stream()
                .map(planillaVehiculoMapper::toDTO)
                .collect(Collectors.toList());
    }
}

