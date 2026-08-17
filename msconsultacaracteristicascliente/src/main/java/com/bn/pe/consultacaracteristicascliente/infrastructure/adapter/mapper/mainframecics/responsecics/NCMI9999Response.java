package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.responsecics;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NCMI9999Response{
    @JsonProperty("NCMI9999OperationResponse")
    private NCMI9999OperationResponse ncmi9999OperationResponse;
}

