package com.bn.pe.consultacaracteristicascliente.application.port.in;

import com.bn.pe.consultacaracteristicascliente.domain.model.GatewayRequest;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.ValidacionClienteResponseDTO;
import reactor.core.publisher.Mono;

/**
 * Puerto de entrada para casos de uso de validación de cliente
 */
public interface ValidarClienteUseCase {

    /**
     * Ejecuta la validación de un cliente contra el mainframe
     *
     * @param request datos de la solicitud de validación
     * @return respuesta con el resultado de la validación
     */
    Mono<ValidacionClienteResponseDTO> ejecutarValidacionCliente(GatewayRequest request);
}
