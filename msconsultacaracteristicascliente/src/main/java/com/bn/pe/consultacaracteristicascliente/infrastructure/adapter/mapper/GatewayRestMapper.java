package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.domain.model.GatewayRequest;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.GatewayRequestDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.TransferRequestDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaConstants;
import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaFieldConfig;
import com.bn.pe.consultacaracteristicascliente.infrastructure.utils.Constants;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre DTOs REST y objetos de dominio.
 * Maneja la construcción de GatewayRequest con los parámetros correctos según el tipo de operación.
 */
@Component
@Slf4j
@AllArgsConstructor
public class GatewayRestMapper {

    private final RequestTramaMapper requestTramaMapper;

    /**
     * Convierte un DTO de consulta directa a objeto de dominio
     *
     * @param dto DTO con los datos de la consulta
     * @return objeto de dominio GatewayRequest
     */
    public GatewayRequest toDomain(GatewayRequestDTO dto) {
        return GatewayRequest.builder()
                .datos(dto.getDatos())
                .filler(dto.getFiller())
                .longitud(dto.getLongitud())
                .transid(dto.getTransid())
                .build();
    }

    /**
     * Convierte un DTO de transferencia a objeto de dominio para operación de verificación.
     * Establece el código de transacción específico para verificación de identidad.
     *
     * @param transferRequestDTO DTO con los datos del cliente a verificar
     * @return objeto de dominio GatewayRequest configurado para verificación
     */
    public GatewayRequest jsonToDomainForVerificacion(TransferRequestDTO transferRequestDTO) {
        return buildGatewayRequest(
                transferRequestDTO,
                Constants.TX_VERIFICAR_IDENTIDAD_DOCUMENTO
        );
    }

    /**
     * Convierte un DTO de transferencia a objeto de dominio para operación de obtención de datos.
     * Establece el código de transacción específico para obtener información del cliente.
     *
     * @param transferRequestDTO DTO con los datos del cliente a consultar
     * @return objeto de dominio GatewayRequest configurado para obtención de datos
     */
    public GatewayRequest jsonToDomainForObtencion(TransferRequestDTO transferRequestDTO) {
        return buildGatewayRequest(
                transferRequestDTO,
                Constants.TX_OBTENER_DATOS_CLIENTE_DOCUMENTO
        );
    }

    /**
     * Convierte un DTO de transferencia a objeto de dominio para operación de obtención de datos.
     * Establece el código de transacción específico para obtener información del cliente.
     *
     * @param transferRequestDTO DTO con los datos del cliente a consultar
     * @return objeto de dominio GatewayRequest configurado para obtención de datos
     */
    public GatewayRequest jsonToDomainForObtenerCuentas(TransferRequestDTO transferRequestDTO) {
        return buildGatewayRequest(
                transferRequestDTO,
                Constants.TX_OBTENER_CUENTAS_DOCUMENTO
        );
    }

    public GatewayRequest jsonToDomainForObtenerTarjetas(TransferRequestDTO transferRequestDTO) {
        return buildGatewayRequest(
                transferRequestDTO,
                Constants.TX_OBTENER_TARJETAS_DOCUMENTO
        );
    }

    private GatewayRequest buildGatewayRequest(TransferRequestDTO dto, String transactionCode) {
        // Establecer el código de transacción antes de generar la trama
        dto.setCTransiD(transactionCode);

        return GatewayRequest.builder()
                .datos(TramaConstants.Request.DATOS_PREFIX + requestTramaMapper.toTrama(dto))
                .filler(TramaConstants.Request.FILLER_FIXED_VALUE)
                .longitud(TramaConstants.Request.LONGITUD_FIXED_VALUE)
                .transid(TramaFieldConfig.CTRANS_DESP)
                .build();
    }

}
