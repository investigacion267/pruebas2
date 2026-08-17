package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Webs {
    @JsonProperty("webs_transid")
    private String websTransid;

    @JsonProperty("webs_longitud")
    private String websLongitud;

    @JsonProperty("webs_datos")
    private String websDatos;

    @JsonProperty("webs_filler")
    private String websFiller;
}
