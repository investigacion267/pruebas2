package com.bn.pe.consultacaracteristicascliente.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GatewayRequest {
    private String datos;
    private String filler;
    private String longitud;
    private String transid;
}
