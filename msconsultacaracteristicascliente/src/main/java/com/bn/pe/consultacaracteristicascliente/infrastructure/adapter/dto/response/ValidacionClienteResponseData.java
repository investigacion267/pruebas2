package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ValidacionClienteResponseData {
    @JsonProperty("nroDeCuentasActivas")
    private String B023;                                // B023 - 15 numérico

    @JsonProperty("nroDeCelular")
    private String B025;                                // B025 - 15 numérico

    @JsonProperty("apellidoPaternoCliente")
    private String B084;                                // B084 - 30 caracteres
    @JsonProperty("apellidoMaternoCliente")
    private String B085;                                // B085 - 30 caracteres
    @JsonProperty("nombresCliente")
    private String B086;                                // B086 - 30 caracteres (M/O)

    @JsonProperty("correoElectronico")
    private String B022;                                // B022- 100 caracteres
    //@JsonProperty("cuentasCliente")
    //private List<ElementoB099> B099;                                // B099 - 2566 caracteres
}
