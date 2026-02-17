// Archivo: com/goldstein/gestor/dto/ClienteDTO.java
package com.goldstein.gestor.dto;

// Asumo que tienes el import de TelefonoClienteDTO
// import com.goldstein.gestor.dto.TelefonoClienteDTO;

import lombok.*;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDTO {
    private Long id;
    private String nombre;
    private String email;
    private String dni;
    private String telefonoPrincipal;
    private List<TelefonoClienteDTO> telefonos;
}