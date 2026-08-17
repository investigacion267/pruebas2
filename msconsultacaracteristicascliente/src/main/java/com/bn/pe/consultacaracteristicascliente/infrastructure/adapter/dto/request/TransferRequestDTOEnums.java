package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

public final class TransferRequestDTOEnums {

    private TransferRequestDTOEnums() {
        throw new UnsupportedOperationException("Utility class");
    }

    @Getter
    @AllArgsConstructor
    public enum TipoDeDocumento {
        DNI("000000000000001"),
        PASAPORTE("000000000000005"),
        RUC("000000000000006"),
        CARNET_EXTRANJERIA("000000000000004");

        private final String codigo;

        public static Optional<TipoDeDocumento> fromString(String value) {
            if (value == null || value.trim().isEmpty()) {
                return Optional.empty();
            }
            try {
                return Optional.of(TipoDeDocumento.valueOf(value.toUpperCase().trim()));
            } catch (IllegalArgumentException e) {
                return Optional.empty();
            }
        }

        public static String getValoresPermitidos() {
            return Arrays.stream(values())
                    .map(Enum::name)
                    .collect(Collectors.joining(", "));
        }
    }

}
