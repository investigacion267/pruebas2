package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy;

import com.bn.pe.consultacaracteristicascliente.domain.exception.GlobalExceptionHandler.ErrorDetail;

import java.util.Optional;

/**
 * Estrategia de validación para campos no nulos y no vacíos.
 * Esta clase no es un componente de Spring y debe ser instanciada manualmente.
 */
public class RequiredFieldValidationStrategy implements ValidationStrategy<String> {

    private final String expectedValues;

    public RequiredFieldValidationStrategy() {
        this.expectedValues = "Valores Numericos o Alfanumericos";
    }

    public RequiredFieldValidationStrategy(String expectedValues) {
        this.expectedValues = expectedValues;
    }

    @Override
    public Optional<ErrorDetail> validate(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            return Optional.of(new ErrorDetail(
                    fieldName,
                    "El campo " + fieldName + " es requerido",
                    expectedValues
            ));
        }
        return Optional.empty();
    }
}
