package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NCMI9999Request {
    @JsonProperty("NCMI9999Operation")
    private Ncmi9999Operation ncmi9999Operation;
}

