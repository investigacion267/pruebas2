package com.bn.pe.consultacaracteristicascliente.domain.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

    private final String mensaje;
    private final Integer httpStatus;

    public BusinessException(String mensaje) {
        super(mensaje);
        this.mensaje = mensaje;
        this.httpStatus = 400;
    }

    public BusinessException(String mensaje, Integer httpStatus) {
        super(mensaje);
        this.mensaje = mensaje;
        this.httpStatus = httpStatus;
    }

    public BusinessException(String mensaje, Throwable cause) {
        super(mensaje, cause);
        this.mensaje = mensaje;
        this.httpStatus = 400;
    }
}
