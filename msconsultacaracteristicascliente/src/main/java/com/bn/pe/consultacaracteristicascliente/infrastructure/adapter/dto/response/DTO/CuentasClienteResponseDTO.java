package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.CuentasClienteResponseData;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.TransferResponseMeta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CuentasClienteResponseDTO {

    // Campos META data
    private TransferResponseMeta meta;
    // Campos DATA response
    private CuentasClienteResponseData data;

    private String datos;

}
