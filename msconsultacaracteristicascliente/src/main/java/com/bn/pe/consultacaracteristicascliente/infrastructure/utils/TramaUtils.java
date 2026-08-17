package com.bn.pe.consultacaracteristicascliente.infrastructure.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utilidades para formateo y padding de campos
 */
public class TramaUtils {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HHmmss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * Padding con ceros a la izquierda para campos numéricos
     */
    public static String padLeftWithZeros(String value, int length) {
        if (value == null || value.isEmpty()) {
            return "0".repeat(length);
        }
        if (value.length() >= length) {
            return value;
        }

        return "0".repeat(length - value.length()) + value;
    }

    /**
     * Padding con espacios a la derecha para campos alfanuméricos
     */
    public static String padRightSpace(String value, int length) {
        if (value.length() >= length) return value.substring(0, length);
        return String.format("%-" + length + "s", value);
    }

    /**
     * Hora actual en formato HHMMSS
     */
    public static String getCurrentTime() {
        return LocalDateTime.now().format(TIME_FORMATTER);
    }

    /**
     * Fecha actual en formato AAAAMMDD
     */
    public static String getCurrentDate() {
        return LocalDateTime.now().format(DATE_FORMATTER);
    }

    /**
     * Extrae substring de manera segura (posición 1-based)
     * Siempre retorna un string, nunca null
     */
    public static String safeSubstring(String source, int start, int length) {
        if (source == null || start < 1 || start > source.length()) {
            return "";
        }
        int startIndex = start - 1;
        int endIndex = Math.min(startIndex + length, source.length());
        return source.substring(startIndex, endIndex);
    }

    /**
     * Limpia espacios y retorna null si está vacío
     */
    public static String cleanSpaces(String value) {
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    /**
     * Verifica si un campo solo contiene ceros
     */
    public static boolean isEmptyNumeric(String value) {
        return value.isEmpty() || value.matches("^0+$");
    }

    /**
     * Verifica si un campo solo contiene espacios
     */
    public static boolean isEmptyAlphanumeric(String value) {
        return value.trim().isEmpty();
    }

    /**
     * Formatea un número con decimales implícitos (últimos 2 dígitos)
     * Ejemplo: "000000000006000" → "60.00"
     */
    public static String formatDecimal(String value) {
        if (isEmptyNumeric(value)) return null;

        try {
            double decimalValue = Long.parseLong(value) / 100.0;
            return String.format("%.2f", decimalValue);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Prepara campo numérico: limpia y aplica padding de ceros
     */
    public static String prepareNumericField(String value, int length) {
        return padLeftWithZeros(value, length);
    }

    /**
     * Prepara campo alfanumérico: aplica padding de espacios a la derecha
     */
    public static String prepareAlphanumericField(String value, int length) {
        if (value == null || value.isEmpty()) {
            return " ".repeat(length);
        }
        return padRightSpace(value, length);
    }
}
