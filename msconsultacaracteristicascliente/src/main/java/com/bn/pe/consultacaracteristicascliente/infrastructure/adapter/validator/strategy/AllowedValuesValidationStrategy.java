package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy;

import com.bn.pe.consultacaracteristicascliente.domain.exception.GlobalExceptionHandler.ErrorDetail;

import java.util.List;
import java.util.Optional;

/**
 * Estrategia de validación para campos con lista de valores permitidos.
 * Esta clase no es un componente de Spring y debe ser instanciada manualmente.
 */
public class AllowedValuesValidationStrategy implements ValidationStrategy<String> {

    private final List<String> allowedValues;
    private final String allowedValuesStr;

    public AllowedValuesValidationStrategy(List<String> allowedValues) {
        this.allowedValues = allowedValues;
        this.allowedValuesStr = String.join(", ", allowedValues);
    }

    @Override
    public Optional<ErrorDetail> validate(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            return Optional.of(new ErrorDetail(
                    fieldName,
                    "El campo " + fieldName + " es requerido",
                    allowedValuesStr
            ));
        }

        if (!allowedValues.contains(value)) {
            return Optional.of(new ErrorDetail(
                    fieldName,
                    "Valor inválido: '" + value + "'",
                    allowedValuesStr
            ));
        }

        return Optional.empty();
    }
}
