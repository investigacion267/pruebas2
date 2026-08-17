package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaConstants;

/**
 * Extractor para manejar valores concatenados separados por espacios en tramas del mainframe.
 * Permite extraer hasta 3 partes de un campo concatenado.
 */
class ConcatenatedFieldExtractor {

    private static final String[] EMPTY_VALUES = {"", "", ""};
    private final String[] values;

    /**
     * Constructor que extrae y separa valores concatenados de una trama
     *
     * @param trama    trama completa
     * @param startPos posición inicial del campo concatenado (1-based)
     * @param endPos   posición final del campo concatenado (1-based)
     */
    public ConcatenatedFieldExtractor(String trama, int startPos, int endPos) {
        String concatenated = extractConcatenatedField(trama, startPos, endPos);
        this.values = concatenated.isBlank()
                ? EMPTY_VALUES
                : normalizeToThreeParts(concatenated.split("\\s+", TramaConstants.ConcatenatedFields.MAX_PARTS));
    }

    /**
     * Extrae el campo concatenado de la trama
     *
     * @param trama    trama completa
     * @param startPos posición inicial (1-based)
     * @param endPos   posición final (1-based)
     * @return campo concatenado extraído y limpio
     */
    private String extractConcatenatedField(String trama, int startPos, int endPos) {
        int start = startPos - 1; // Convertir a 0-based
        int end = Math.min(endPos - 1, trama.length());
        return trama.substring(start, end).trim();
    }

    /**
     * Normaliza el array de partes para que siempre tenga exactamente 3 elementos
     *
     * @param parts array original de partes
     * @return array normalizado de 3 elementos
     */
    private String[] normalizeToThreeParts(String[] parts) {
        if (parts.length == TramaConstants.ConcatenatedFields.MAX_PARTS) {
            return parts;
        }

        String[] result = new String[TramaConstants.ConcatenatedFields.MAX_PARTS];
        System.arraycopy(parts, 0, result, 0, Math.min(parts.length, TramaConstants.ConcatenatedFields.MAX_PARTS));

        // Llenar con strings vacíos las posiciones no utilizadas
        for (int i = parts.length; i < TramaConstants.ConcatenatedFields.MAX_PARTS; i++) {
            result[i] = "";
        }

        return result;
    }

    /**
     * Obtiene el valor en la posición especificada (0-based)
     *
     * @param index índice del valor (0, 1 o 2)
     * @return valor en la posición especificada
     * @throws IndexOutOfBoundsException si el índice está fuera de rango
     */
    public String getValue(int index) {
        if (index < 0 || index >= TramaConstants.ConcatenatedFields.MAX_PARTS) {
            throw new IndexOutOfBoundsException(
                    "Index must be between 0 and " + (TramaConstants.ConcatenatedFields.MAX_PARTS - 1));
        }
        return values[index];
    }
}
