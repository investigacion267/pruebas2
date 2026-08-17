package com.bn.pe.consultacaracteristicascliente.domain.exception;

import lombok.Getter;

import java.util.List;

@Getter
public class ValidationException extends RuntimeException {
    private final List<GlobalExceptionHandler.ErrorDetail> errores;

    public ValidationException(List<GlobalExceptionHandler.ErrorDetail> errores) {
        super("Error de validación");
        this.errores = errores;
    }
}
