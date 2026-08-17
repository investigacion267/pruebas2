package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.in;

import com.bn.pe.consultacaracteristicascliente.application.port.in.ObtenerInformacionClienteUseCase;
import com.bn.pe.consultacaracteristicascliente.application.port.in.ValidarClienteUseCase;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.GatewayRequestDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.TransferRequestDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.CuentasClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.InformacionClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.ValidacionClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.GatewayRestMapper;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.TransferRequestValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import javax.validation.Valid;

/**
 * Controlador REST para operaciones de consulta al mainframe.
 * Delega la lógica de negocio a los casos de uso correspondientes.
 */
@Slf4j
@RestController
@RequestMapping("/msconsultacaracteristicascliente")
@RequiredArgsConstructor
public class GatewayController {

    private final ValidarClienteUseCase validarClienteUseCase;
    private final ObtenerInformacionClienteUseCase obtenerInformacionClienteUseCase;
    private final GatewayRestMapper mapper;
    private final TransferRequestValidator transferRequestValidator;

    private static final String TRACE_ID_HEADER = "X-Correlation-ID";

    @PostMapping("/consulta")
    public Mono<ResponseEntity<ValidacionClienteResponseDTO>> enviarConsulta(
            @RequestBody GatewayRequestDTO requestDTO) {
        log.info("Request Consulta Entrante  {}", requestDTO.toString());
        return validarClienteUseCase.ejecutarValidacionCliente(mapper.toDomain(requestDTO))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/verificacion")
    public Mono<ResponseEntity<ValidacionClienteResponseDTO>> verificarClientePorDocumento(
            @RequestHeader(value = TRACE_ID_HEADER, required = false) String traceId,
            @Valid @RequestBody TransferRequestDTO requestDTO) {
        log.info("[TraceID: {}] Verificación Request Entrante: {}", traceId, requestDTO);

        return transferRequestValidator.validateReactive(requestDTO)
                .doOnNext(validRequest ->
                        log.info("[TraceID: {}] Verificación validado: {}", traceId, validRequest))
                .flatMap(validRequest ->
                        validarClienteUseCase.ejecutarValidacionCliente(
                                mapper.jsonToDomainForVerificacion(validRequest)))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/obtencion")
    public Mono<ResponseEntity<InformacionClienteResponseDTO>> obtenerDatosClientePorDocumento(
            @RequestHeader(value = TRACE_ID_HEADER, required = false) String traceId,
            @Valid @RequestBody TransferRequestDTO requestDTO) {
        log.info("[TraceID: {}] Obtención Request Entrante: {}", traceId, requestDTO);

        return transferRequestValidator.validateReactive(requestDTO)
                .doOnNext(validRequest ->
                        log.info("[TraceID: {}] Obtención validado: {}", traceId, validRequest))
                .flatMap(validRequest ->
                        obtenerInformacionClienteUseCase.ejecutarObtenerInformacionCliente(
                                mapper.jsonToDomainForObtencion(validRequest)))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/obtenercuentas")
    public Mono<ResponseEntity<CuentasClienteResponseDTO>> obtenerCuentasClientePorDocumento(
            @RequestHeader(value = TRACE_ID_HEADER, required = false) String traceId,
            @Valid @RequestBody TransferRequestDTO requestDTO) {
        log.info("[TraceID: {}] Obtenercuentas Request Entrante: {}", traceId, requestDTO);

        return transferRequestValidator.validateReactive(requestDTO)
                .doOnNext(validRequest ->
                        log.info("[TraceID: {}] Obtenercuentas validado: {}", traceId, validRequest))
                .flatMap(validRequest ->
                        obtenerInformacionClienteUseCase.ejecutarObtenerCuentasCliente(
                                mapper.jsonToDomainForObtenerCuentas(validRequest)))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/obtenertarjetas")
    public Mono<ResponseEntity<CuentasClienteResponseDTO>> obtenerTarjetasClientePorDocumento(
            @RequestHeader(value = TRACE_ID_HEADER, required = false) String traceId,
            @Valid @RequestBody TransferRequestDTO requestDTO) {
        log.info("[TraceID: {}] Obtenertarjetas Request Entrante: {}", traceId, requestDTO);

        return transferRequestValidator.validateReactive(requestDTO)
                .doOnNext(validRequest ->
                        log.info("[TraceID: {}] Obtenertarjetas validado: {}", traceId, validRequest))
                .flatMap(validRequest ->
                        obtenerInformacionClienteUseCase.ejecutarObtenerCuentasCliente(
                                mapper.jsonToDomainForObtenerTarjetas(validRequest)))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

}
