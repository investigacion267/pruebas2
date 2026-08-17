package com.bn.pe.consultacaracteristicascliente.application.port.out;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.NCMI9999Request;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.responsecics.NCMI9999Response;
import reactor.core.publisher.Mono;


public interface GatewayRestPort {
    Mono<NCMI9999Response> enviarTramaConsulta(NCMI9999Request request);
}