package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.application.port.out.B099ParserPort;
import com.bn.pe.consultacaracteristicascliente.domain.exception.BusinessException;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.*;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.CuentasClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.InformacionClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.DTO.ValidacionClienteResponseDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.TramaHeaderValidator;
import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaFieldConfig.ResponseField;
import com.bn.pe.consultacaracteristicascliente.infrastructure.utils.Constants;
import com.bn.pe.consultacaracteristicascliente.infrastructure.utils.TramaUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper para convertir tramas de respuesta del mainframe a DTOs.
 * Extrae y mapea campos según la especificación de posiciones definida.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ResponseTramaMapper {

    private final TramaHeaderValidator tramaHeaderValidator;
    private final B099ParserPort b099ParserPort;

    /**
     * Convierte una trama de respuesta de validación de cliente a DTO
     *
     * @param tramaCompleta trama completa recibida del mainframe
     * @return DTO con los datos de validación del cliente
     */
    public ValidacionClienteResponseDTO fromValidationClientTrama(String tramaCompleta) {
        tramaHeaderValidator.validateHeader(tramaCompleta);
        String trama = tramaHeaderValidator.extractBody(tramaCompleta);

        // Extraer campos concatenados una sola vez
        ConcatenatedFieldExtractor concatenatedFields = new ConcatenatedFieldExtractor(
                trama,
                ResponseField.B084.getPosition(),
                ResponseField.B086.getPosition() + ResponseField.B086.getLength()
        );

        return ValidacionClienteResponseDTO.builder()
                .datos(tramaCompleta)
                .meta(buildTransferResponseMeta(trama))
                .data(ValidacionClienteResponseData.builder()
                        .B023(extractFieldNumeric(trama, ResponseField.B023))
                        .B025(extractFieldTrimmed(trama, ResponseField.B025))
                        .B084(concatenatedFields.getValue(0))
                        .B085(concatenatedFields.getValue(1))
                        .B086(concatenatedFields.getValue(2))
                        .B022(extractFieldTrimmed(trama, ResponseField.B022))
                        //.B099(extractB099List(trama))
                        .build())
                .build();
    }

    /**
     * Convierte una trama de respuesta de información de cliente a DTO
     *
     * @param tramaCompleta trama completa recibida del mainframe
     * @return DTO con la información completa del cliente
     */
    public InformacionClienteResponseDTO fromObtainingClientInformationTrama(String tramaCompleta) {

        tramaHeaderValidator.validateHeader(tramaCompleta);
        String trama = tramaHeaderValidator.extractBody(tramaCompleta);

        return InformacionClienteResponseDTO.builder()

                .meta(buildTransferResponseMeta(trama))
                .data(InformacionClienteResponseData.builder()
                        // Strings
                        .B020(extractFieldTrimmed(trama, ResponseField.B020))
                        .B021(extractFieldTrimmed(trama, ResponseField.B021))
                        .B022(extractFieldTrimmed(trama, ResponseField.B022))

                        // Numéricos
                        .B023(extractFieldNumeric(trama, ResponseField.B023))
                        .B025(extractFieldNumeric(trama, ResponseField.B025))
                        .B027(extractFieldNumeric(trama, ResponseField.B027))

                        // Alfanuméricos
                        .B083(extractFieldTrimmed(trama, ResponseField.B083))

                        // Campos concatenados - Ocupación
                        .B084(extractFieldTrimmed(trama, ResponseField.B084))
                        .B085(extractFieldTrimmed(trama, ResponseField.B085))

                        // Campos concatenados - Lugar de trabajo
                        .B086(extractFieldTrimmed(trama, ResponseField.B086))
                        .B087(extractFieldTrimmed(trama, ResponseField.B087))

                        // Campos concatenados - Nickname
                        .B088(extractFieldTrimmed(trama, ResponseField.B088))
                        .B089(extractFieldTrimmed(trama, ResponseField.B089))

                        // Resto de campos
                        .B090(extractFieldTrimmed(trama, ResponseField.B090))
                        .B091(extractFieldTrimmed(trama, ResponseField.B091))
                        .B092(extractFieldTrimmed(trama, ResponseField.B092))
                        .B093(extractFieldTrimmed(trama, ResponseField.B093))
                        .B094(extractFieldTrimmed(trama, ResponseField.B094))
                        .B095(extractFieldTrimmed(trama, ResponseField.B095))
                        .B096(extractFieldTrimmed(trama, ResponseField.B096))
                        .B097(extractFieldTrimmed(trama, ResponseField.B097))
                        .B098(extractFieldTrimmed(trama, ResponseField.B098))
                        .B099(extractFieldTrimmed(trama, ResponseField.B099))
                        .build())
                .build();
    }

    /**
     * Convierte una trama de respuesta de cuentas de cliente a DTO
     *
     * @param tramaCompleta trama completa recibida del mainframe
     * @return DTO con la información completa del cliente
     */
    public CuentasClienteResponseDTO fromObtainingClientAccountsTrama(String tramaCompleta) {
        tramaHeaderValidator.validateHeader(tramaCompleta);
        String trama = tramaHeaderValidator.extractBody(tramaCompleta);

        // Extraer campos concatenados una sola vez
        ConcatenatedFieldExtractor concatenatedFields = new ConcatenatedFieldExtractor(
                trama,
                ResponseField.B084.getPosition(),
                ResponseField.B086.getPosition() + ResponseField.B086.getLength()
        );

        return CuentasClienteResponseDTO.builder()
                .datos(tramaCompleta)
                .meta(buildTransferResponseMeta(trama))
                .data(CuentasClienteResponseData.builder()
                        // Strings
                        .B023(extractFieldNumeric(trama, ResponseField.B023))
                        .B084(concatenatedFields.getValue(0))
                        .B085(concatenatedFields.getValue(1))
                        .B086(concatenatedFields.getValue(2))
                        .B099(extractB099List(trama))
                        .build())
                .build();
    }


    /**
     * Construye el objeto de metadata común para ambos tipos de respuesta
     *
     * @param trama cuerpo de la trama sin header
     * @return metadata de la respuesta
     */
    private TransferResponseMeta buildTransferResponseMeta(String trama) {
        return TransferResponseMeta.builder()
                .B001(extractField(trama, ResponseField.B001))
                .B002(extractField(trama, ResponseField.B002))
                .B003(extractField(trama, ResponseField.B003))
                .B004(extractField(trama, ResponseField.B004))
                .B005(extractField(trama, ResponseField.B005))
                .B006(extractFieldTrimmed(trama, ResponseField.B006))
                .B012(extractFieldTrimmed(trama, ResponseField.B012))
                .B013(extractResponseCode(trama, ResponseField.B013))
                .B014(extractFieldTrimmed(trama, ResponseField.B014))
                .B015(extractFieldTrimmed(trama, ResponseField.B015))
                .B017(extractFieldTrimmed(trama, ResponseField.B017))
                .B018(extractFieldTrimmed(trama, ResponseField.B018))
                .build();
    }

    private String extractField(String trama, ResponseField field) {
        String value = TramaUtils.safeSubstring(trama, field.getPosition(), field.getLength());
        return value.isEmpty() ? null : value;
    }

    private String extractFieldTrimmed(String trama, ResponseField field) {
        String value = TramaUtils.safeSubstring(trama, field.getPosition(), field.getLength());
        return TramaUtils.isEmptyAlphanumeric(value) ? null : TramaUtils.cleanSpaces(value);
    }

    private String extractFieldNumeric(String trama, ResponseField field) {
        String value = TramaUtils.safeSubstring(trama, field.getPosition(), field.getLength());

        if (TramaUtils.isEmptyNumeric(value)) {
            return "0";
        }

        String cleaned = value.trim().replaceFirst("^0+(?!$)", "");
        return cleaned.isEmpty() ? "0" : cleaned;
    }

    private String extractResponseCode(String trama, ResponseField field) {
        String value = TramaUtils.safeSubstring(trama, field.getPosition(), field.getLength());
        if (value.isBlank()) {
            throw new BusinessException("El campo de respuesta está ausente o vacío en la trama", 500);
        }
        return Constants.SUCCESS_CODE.equals(value) ? "SUCCESS" : "ERROR";
    }

    private List<ElementoB099> extractB099List(String trama) {
        String rawValue = extractField(trama, ResponseField.B099);
        return b099ParserPort.parse(rawValue);
    }
}
