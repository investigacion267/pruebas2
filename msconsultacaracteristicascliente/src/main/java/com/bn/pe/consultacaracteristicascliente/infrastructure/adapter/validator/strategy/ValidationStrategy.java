package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy;

import com.bn.pe.consultacaracteristicascliente.domain.exception.GlobalExceptionHandler.ErrorDetail;

import java.util.Optional;

/**
 * Estrategia de validación para campos específicos.
 * Permite agregar nuevas validaciones sin modificar código existente (OCP).
 */
public interface ValidationStrategy<T> {

    /**
     * Valida un campo específico
     *
     * @param value     valor a validar
     * @param fieldName nombre del campo para mensajes de error
     * @return Optional con el detalle del error si la validación falla, Optional.empty() si es válido
     */
    Optional<ErrorDetail> validate(T value, String fieldName);
}
