package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GatewayResponseDTO {
    private String datos;
    private String filler;
    private String mensaje;
    private String msgno;

}
