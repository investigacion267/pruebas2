package com.bn.pe.consultacaracteristicascliente.application.port.in;

import com.bn.pe.consultacaracteristicascliente.domain.model.GatewayRequest;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.CuentasClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.InformacionClienteResponseDTO;
import reactor.core.publisher.Mono;

/**
 * Puerto de entrada para casos de uso de obtención de información de cliente
 */
public interface ObtenerInformacionClienteUseCase {

    /**
     * Ejecuta la obtención de información detallada de un cliente desde el mainframe
     *
     * @param request datos de la solicitud de información
     * @return respuesta con la información del cliente
     */
    Mono<InformacionClienteResponseDTO> ejecutarObtenerInformacionCliente(GatewayRequest request);

    Mono<CuentasClienteResponseDTO> ejecutarObtenerCuentasCliente(GatewayRequest request);

}
