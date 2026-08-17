package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy;

import com.bn.pe.consultacaracteristicascliente.domain.exception.GlobalExceptionHandler.ErrorDetail;

import java.util.Optional;
import java.util.function.Function;

/**
 * Estrategia de validación para campos que deben corresponder a valores enum.
 * Esta clase no es un componente de Spring y debe ser instanciada manualmente.
 */
public class EnumValidationStrategy<T> implements ValidationStrategy<String> {

    private final Function<String, Optional<T>> enumParser;
    private final String allowedValues;

    public EnumValidationStrategy(Function<String, Optional<T>> enumParser, String allowedValues) {
        this.enumParser = enumParser;
        this.allowedValues = allowedValues;
    }

    @Override
    public Optional<ErrorDetail> validate(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            return Optional.of(new ErrorDetail(
                    fieldName,
                    "El campo " + fieldName + " es requerido",
                    allowedValues
            ));
        }

        if (enumParser.apply(value).isEmpty()) {
            return Optional.of(new ErrorDetail(
                    fieldName,
                    "Valor inválido: '" + value + "'",
                    allowedValues
            ));
        }

        return Optional.empty();
    }
}
