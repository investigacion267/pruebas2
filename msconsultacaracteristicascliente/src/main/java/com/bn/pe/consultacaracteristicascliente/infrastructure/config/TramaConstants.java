package com.bn.pe.consultacaracteristicascliente.infrastructure.config;

/**
 * Constantes relacionadas con el procesamiento de tramas del mainframe
 */
public final class TramaConstants {

    private TramaConstants() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Constantes para el procesamiento de respuestas de trama
     */
    public static final class Response {
        private Response() {
            throw new UnsupportedOperationException("Utility class");
        }

        /**
         * Longitud total del encabezado en la respuesta de trama
         */
        public static final int HEADER_LENGTH = 1176;

        /**
         * Posición inicial del encabezado en la respuesta de trama
         */
        public static final int HEADER_START = 1000;
    }

    /**
     * Constantes para el procesamiento de requests de trama
     */
    public static final class Request {
        private Request() {
            throw new UnsupportedOperationException("Utility class");
        }

        /**
         * Prefijo para el campo datos en el gateway request
         */
        public static final String DATOS_PREFIX = "9999";

        /**
         * Valor fijo para el campo longitud
         */
        public static final String LONGITUD_FIXED_VALUE = "9999";

        /**
         * Valor fijo para el campo filler (17 ceros)
         */
        public static final String FILLER_FIXED_VALUE = "00000000000000000";
    }

    /**
     * Constantes para el parser B099
     */
    public static final class B099 {
        private B099() {
            throw new UnsupportedOperationException("Utility class");
        }

        /**
         * Posición final del primer atributo en cada elemento
         */
        public static final int ATTR_A_END = 2;

        /**
         * Posición final del segundo atributo en cada elemento
         */
        public static final int ATTR_B_END = 20;

        /**
         * Posición final del tercero atributo en cada elemento
         */
        public static final int ATTR_C_END = 37;

        /**
         * Posición final del cuarto atributo en cada elemento
         */
        public static final int ATTR_D_END = 39;

        /**
         * Posición final del quinto atributo en cada elemento
         */
        public static final int ATTR_E_END = 47;

        /**
         * Posición final del sexto atributo en cada elemento
         */
        public static final int ATTR_F_END = 63;

        /**
         * Posición final del septimo atributo en cada elemento
         */
        public static final int ATTR_G_END = 64;

        /**
         * Posición final del octavo atributo en cada elemento
         */
        public static final int ATTR_H_END = 67;


        /**
         * Posición final del ultimo atributo en cada elemento
         */
        public static final int ATTR_FINAL_END = 90;


        /**
         * Delimitador entre elementos B099
         */
        public static final String DELIMITER = "\\|";
    }

    /**
     * Constantes para campos concatenados
     */
    public static final class ConcatenatedFields {
        private ConcatenatedFields() {
            throw new UnsupportedOperationException("Utility class");
        }

        /**
         * Número máximo de partes en un campo concatenado
         */
        public static final int MAX_PARTS = 3;
    }
}
