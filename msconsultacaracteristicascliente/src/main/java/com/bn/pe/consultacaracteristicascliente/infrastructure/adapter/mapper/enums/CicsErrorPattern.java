package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

@Getter
@RequiredArgsConstructor
public enum CicsErrorPattern {

    GENERIC_RESOURCE_EXCEPTION("ERROR EN RECURSO", "Error de recurso en CICS"),
    OPERATION_NO_PROCESSED("OPERACION NO PROCESADA", "La operacion no se procesó");

    private final String pattern;
    private final String message;

    public static Optional<CicsErrorPattern> findMatch(String header) {
        return Arrays.stream(values())
                .filter(e -> header.contains(e.pattern))
                .findFirst();
    }
}

