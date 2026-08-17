package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ElementoB099 {
    private String SegmentoDeCuenta;
    private String nroDeCuenta;
    private String saldoDisponible;
    private String tipoDeCuenta;
    private String fechaAfiliacion;
    private String nroDeTarjeta;
    private String tipoDeTarjeta;
    private String divisa;
}
