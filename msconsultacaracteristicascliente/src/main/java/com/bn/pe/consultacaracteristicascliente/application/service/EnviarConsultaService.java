package com.bn.pe.consultacaracteristicascliente.application.service;

import com.bn.pe.consultacaracteristicascliente.application.port.in.EnviarConsultaUseCase;
import com.bn.pe.consultacaracteristicascliente.application.port.in.ObtenerInformacionClienteUseCase;
import com.bn.pe.consultacaracteristicascliente.application.port.in.ValidarClienteUseCase;
import com.bn.pe.consultacaracteristicascliente.application.port.out.GatewayRestPort;
import com.bn.pe.consultacaracteristicascliente.domain.exception.BusinessException;
import com.bn.pe.consultacaracteristicascliente.domain.model.GatewayRequest;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.CuentasClienteResponseData;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.CuentasClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.InformacionClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.ValidacionClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.ResponseTramaMapper;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.RestRequestMapper;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.NCMI9999Request;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.Webs;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.responsecics.NCMI9999OperationResponse;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.responsecics.NCMI9999Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Optional;

/**
 * Servicio de aplicación que implementa los casos de uso de consulta al mainframe.
 * Coordina la conversión de objetos de dominio a REST y el procesamiento de respuestas.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EnviarConsultaService implements EnviarConsultaUseCase, ValidarClienteUseCase, ObtenerInformacionClienteUseCase {

    private final GatewayRestPort gatewayRestPort;
    private final ResponseTramaMapper responseTramaMapper;
    private final RestRequestMapper restRequestMapper;

    @Override
    public Mono<ValidacionClienteResponseDTO> ejecutarValidacionCliente(GatewayRequest request) {
        log.info("Request.getDatos enviados a mainframe : {} ", request);
        NCMI9999Request restRequest = restRequestMapper.gatewayRequestToRestCicsRequest(request);

        return gatewayRestPort.enviarTramaConsulta(restRequest)
                .map(this::mapearValidacionClienteRespuesta);
    }

    @Override
    public Mono<InformacionClienteResponseDTO> ejecutarObtenerInformacionCliente(GatewayRequest request) {
        log.info("Request.getDatos enviados a mainframe : {} ", request);
        NCMI9999Request restRequest = restRequestMapper.gatewayRequestToRestCicsRequest(request);

        return gatewayRestPort.enviarTramaConsulta(restRequest)
                .map(this::mapearObtenerInformacionClienteRespuesta);
    }

    @Override
    public Mono<CuentasClienteResponseDTO> ejecutarObtenerCuentasCliente(GatewayRequest request) {
        log.info("Request.getDatos enviados a mainframe : {} ", request);
        NCMI9999Request restRequest = restRequestMapper.gatewayRequestToRestCicsRequest(request);

        return gatewayRestPort.enviarTramaConsulta(restRequest)
                .map(this::mapearObtenerCuentasClienteRespuesta);
    }

    private ValidacionClienteResponseDTO mapearValidacionClienteRespuesta(NCMI9999Response response) {
        return responseTramaMapper.fromValidationClientTrama(obtenerTrama(response));
    }

    private InformacionClienteResponseDTO mapearObtenerInformacionClienteRespuesta(NCMI9999Response response) {
        return responseTramaMapper.fromObtainingClientInformationTrama(obtenerTrama(response));
    }

    private CuentasClienteResponseDTO mapearObtenerCuentasClienteRespuesta(NCMI9999Response response) {
        return responseTramaMapper.fromObtainingClientAccountsTrama(obtenerTrama(response));
    }

    private String obtenerTrama(NCMI9999Response response) {
        return Optional.ofNullable(response)
                .map(NCMI9999Response::getNcmi9999OperationResponse)
                .map(NCMI9999OperationResponse::getWebs)
                .map(Webs::getWebsDatos)
                .filter(t -> !t.trim().isEmpty())
                .orElseThrow(() -> new BusinessException("RESPUESTA INVÁLIDA O VACÍA DE CICS", 503));
    }

}
