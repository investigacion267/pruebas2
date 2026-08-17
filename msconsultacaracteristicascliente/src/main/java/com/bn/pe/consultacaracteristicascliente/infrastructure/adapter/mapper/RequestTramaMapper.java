package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.TransferRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir TransferRequestDTO a trama de texto plano según especificación del mainframe.
 * Delega la construcción de secciones específicas al TramaBuilder.
 */
@Component
@RequiredArgsConstructor
public class RequestTramaMapper {

    private final TramaBuilder tramaBuilder;

    /**
     * Convierte el DTO de request a la trama completa siguiendo la estructura del mainframe.
     * La trama se construye en secciones:
     * - Header fijo (B000-B013): campos de identificación y control
     * - Campos variables (B014-B072): tipo de documento y campos numéricos
     * - Campos alfanuméricos (B074-B104): número de documento y campos de texto
     * - Cierre (B106-B107): delimitador final y padding
     *
     * @param request DTO con los 24 campos requeridos
     * @return String con la trama completa formateada de 1051 caracteres
     */
    public String toTrama(TransferRequestDTO request) {
        StringBuilder trama = new StringBuilder();

        // Construir cada sección de la trama
        trama.append(tramaBuilder.buildHeaderSection(request));
        trama.append(tramaBuilder.buildVariableFieldsSection(request));
        trama.append(tramaBuilder.buildAlphanumericFieldsSection(request));
        trama.append(tramaBuilder.buildClosingSection());

        return trama.toString();
    }
}
