package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.TransferResponseMeta;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.ValidacionClienteResponseData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta de la transferencia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ValidacionClienteResponseDTO {

    // Campos META data
    private TransferResponseMeta meta;
    // Campos DATA response
    private ValidacionClienteResponseData data;

    private String datos;

}
