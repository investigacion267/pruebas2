package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.InformacionClienteResponseData;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.TransferResponseMeta;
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
public class InformacionClienteResponseDTO {

    // Campos META data
    private TransferResponseMeta meta;
    // Campos DATA response
    private InformacionClienteResponseData data;

    private String datos;

}
