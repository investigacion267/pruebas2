package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.domain.model.GatewayRequest;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.NCMI9999Request;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.Ncmi9999Operation;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.Webs;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre objetos de dominio y objetos REST generados
 */
@Component
public class RestRequestMapper {

    /**
     * Convierte un GatewayRequest del dominio a un objeto EnviarTramaConsulta de REST
     *
     * @param domainRequest objeto de dominio con los datos de la solicitud
     * @return objeto REST listo para enviar al mainframe
     */
    public NCMI9999Request gatewayRequestToRestCicsRequest(GatewayRequest domainRequest) {
        return NCMI9999Request.builder()
                .ncmi9999Operation(Ncmi9999Operation.builder()
                        .webs(Webs.builder()
                                .websDatos(domainRequest.getDatos())
                                .websFiller(domainRequest.getFiller())
                                .websLongitud(domainRequest.getLongitud())
                                .websTransid(domainRequest.getTransid())
                                .build())
                        .build())
                .build();
    }
}
