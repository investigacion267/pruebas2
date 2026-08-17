package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.TransferRequestDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaFieldConfig;
import com.bn.pe.consultacaracteristicascliente.infrastructure.utils.TramaUtils;
import org.springframework.stereotype.Component;

/**
 * Builder para construir tramas por secciones siguiendo la especificación del mainframe.
 * Cada método construye una sección específica de la trama.
 */
@Component
public class TramaBuilder {

    /**
     * Construye la sección de encabezado fijo de la trama (B000-B013)
     *
     * @param request DTO con los datos del request
     * @return StringBuilder con el encabezado construido
     */
    public StringBuilder buildHeaderSection(TransferRequestDTO request) {
        StringBuilder trama = new StringBuilder();

        // ===== HEADER FIJO =====
        // B000: CTRANS-DESP (pos 1, len 4)
        trama.append(TramaFieldConfig.CTRANS_DESP);

        // B001: CCANAL (pos 5, len 3)
        trama.append(request.getCcanal());

        // B002: CTRANSID (pos 8, len 4)
        trama.append(request.getCTransiD());

        // B003: CUSERID (pos 12, len 4)
        trama.append(TramaFieldConfig.CUSERID);

        // B004: CSUPERVID (pos 16, len 4)
        trama.append(TramaFieldConfig.CSUPERVID);

        // B005: CLOG-TRSR (pos 20, len 6) - Hora actual HHMMSS
        trama.append(TramaUtils.getCurrentTime());

        // B006: CLOG-TRSQ (pos 26, len 1)
        trama.append(TramaFieldConfig.CLOG_TRSQ);

        // B007: CCAUSAL (pos 27, len 3)
        trama.append(request.getCcanal());

        // B008: HTERM (pos 30, len 6) - Hora actual HHMMSS
        trama.append(TramaUtils.getCurrentTime());

        // B009: FTERM (pos 36, len 8) - Fecha actual AAAAMMDD
        trama.append(TramaUtils.getCurrentDate());

        // B010: CLOG-EXTOR (pos 44, len 7)
        trama.append(TramaFieldConfig.CLOG_EXTOR);

        // B011: DELIM-NUM (pos 51, len 1)
        trama.append(TramaFieldConfig.DELIM_NUM);

        // B012: DELIM-ALF (pos 52, len 1)
        trama.append(TramaFieldConfig.DELIM_ALF);

        // B013: FILLER (pos 53, len 18)
        trama.append(TramaFieldConfig.FILLER_18);

        return trama;
    }

    /**
     * Construye la sección de campos variables con el documento del cliente (B014-B072)
     *
     * @param request DTO con los datos del request
     * @return StringBuilder con los campos variables
     */
    public StringBuilder buildVariableFieldsSection(TransferRequestDTO request) {
        StringBuilder trama = new StringBuilder();

        // ===== CAMPOS VARIABLES =====
        // B014: TIPO DE DOCUMENTO (pos 71, len 15)
        trama.append(TramaUtils.prepareNumericField(request.getTipoDeDocumento(), 15));
        trama.append(TramaFieldConfig.DELIM_NUM);

        // B016 a B072 CAMPOS-NUM fijos (29 campos de 15 caracteres + delimitadores)
        appendNumericFieldsWithDelimiters(trama, 29);

        return trama;
    }

    /**
     * Construye la sección de campos alfanuméricos con el número de documento (B074-B104)
     *
     * @param request DTO con los datos del request
     * @return StringBuilder con los campos alfanuméricos
     */
    public StringBuilder buildAlphanumericFieldsSection(TransferRequestDTO request) {
        StringBuilder trama = new StringBuilder();

        // ===== CAMPOS ALFANUMÉRICOS CON DELIMITADOR @ =====
        // B074: NUMERO DE DOCUMENTO (pos 551, len 30) El documento es de 12 cifras
        trama.append(TramaUtils.prepareAlphanumericField(
                TramaUtils.padLeftWithZeros(request.getNroDeDocumento(), 12), 30));
        trama.append(TramaFieldConfig.DELIM_ALF);

        // B076 a B102 CAMPOS-ALFANUMÉRICO fijos (14 campos de 30 caracteres + delimitadores)
        appendAlphanumericFieldsWithDelimiters(trama, 14);

        // B104: CAMPO-ALFANUMÉRICO (pos 1016, len 30) - Valor fijo espacios
        trama.append(TramaFieldConfig.CAMPO_ALF_SPACE);
        trama.append(TramaFieldConfig.DELIM_ALF);

        return trama;
    }

    /**
     * Construye la sección final de la trama (B106-B107)
     *
     * @return StringBuilder con el cierre de la trama
     */
    public StringBuilder buildClosingSection() {
        StringBuilder trama = new StringBuilder();

        // B106: DELIM-FIN (pos 1047, len 1)
        trama.append(TramaFieldConfig.DELIM_FIN);

        // B107: FILLER (pos 1048, len 3)
        trama.append(TramaFieldConfig.FILLER_3);

        return trama;
    }

    /**
     * Agrega múltiples campos numéricos con sus delimitadores
     *
     * @param trama     StringBuilder donde se agregarán los campos
     * @param count     número de campos a agregar
     */
    private void appendNumericFieldsWithDelimiters(StringBuilder trama, int count) {
        for (int i = 0; i < count; i++) {
            trama.append(TramaFieldConfig.CAMPO_NUM_ZERO);
            trama.append(TramaFieldConfig.DELIM_NUM);
        }
    }

    /**
     * Agrega múltiples campos alfanuméricos con sus delimitadores
     *
     * @param trama     StringBuilder donde se agregarán los campos
     * @param count     número de campos a agregar
     */
    private void appendAlphanumericFieldsWithDelimiters(StringBuilder trama, int count) {
        for (int i = 0; i < count; i++) {
            trama.append(TramaFieldConfig.CAMPO_ALF_SPACE);
            trama.append(TramaFieldConfig.DELIM_ALF);
        }
    }
}
