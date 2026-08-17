package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para el request de transferencia con 24 campos
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferRequestDTO {
    private String ccanal;                            // B001 - 03 caracteres - 02 valores SMP / WEB
    private String cTransiD;                          // B002 - 04 dígitos numéricos
    private String tipoDeDocumento;                   // B014 - 15 dígitos numéricos
    private String nroDeDocumento;                      // B074 - 30 caracteres
}
