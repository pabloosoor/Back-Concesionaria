package com.goldstein.gestor.dto;

import com.goldstein.gestor.models.TelefonoCliente;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ListaVerificacionDTO {

    private Long id;
    private String item;
    private boolean completado;
    private LocalDateTime createdAt;
    private com.goldstein.gestor.enums.ResultadoVerificacion resultado;

}
