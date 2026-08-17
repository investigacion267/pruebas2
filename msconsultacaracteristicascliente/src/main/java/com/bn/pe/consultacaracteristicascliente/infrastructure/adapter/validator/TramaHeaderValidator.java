package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator;

import com.bn.pe.consultacaracteristicascliente.domain.exception.BusinessException;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.enums.CicsErrorPattern;
import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaConstants;
import com.bn.pe.consultacaracteristicascliente.infrastructure.utils.Constants;
import org.springframework.stereotype.Component;

/**
 * Validador especializado para encabezados de respuestas de trama del mainframe
 */
@Component
public class TramaHeaderValidator {

    /**
     * Valida el encabezado de una trama completa del mainframe
     *
     * @param tramaCompleta trama completa recibida del mainframe
     * @throws BusinessException si el encabezado contiene errores
     */
    public void validateHeader(String tramaCompleta) {
        String header = tramaCompleta.substring(
                TramaConstants.Response.HEADER_START,
                TramaConstants.Response.HEADER_LENGTH
        );

        CicsErrorPattern.findMatch(header)
                .ifPresent(error -> {
                    throw new BusinessException(error.getMessage(), 500);
                });
    }

    /**
     * Extrae el cuerpo de la trama sin el encabezado
     *
     * @param tramaCompleta trama completa recibida del mainframe
     * @return cuerpo de la trama sin el encabezado
     */
    public String extractBody(String tramaCompleta) {
        return tramaCompleta.substring(TramaConstants.Response.HEADER_LENGTH);
    }
}
