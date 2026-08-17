package com.bn.pe.consultacaracteristicascliente.domain.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(WebExchangeBindException ex) {
        log.error("Error de validación: {}", ex.getMessage());

        List<ErrorDetail> errores = ex.getBindingResult().getAllErrors().stream()
                .map(error -> {
                    String campo = ((FieldError) error).getField();
                    String mensaje = error.getDefaultMessage();
                    log.error("Campo: {} - Error: {}", campo, mensaje);
                    return new ErrorDetail(campo, mensaje, null);
                })
                .collect(Collectors.toList());

        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Error de validación", errores);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {
        log.error("Error de validación personalizada con {} errores", ex.getErrores().size());
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Error de validación", ex.getErrores());
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex) {
        log.error("Error de negocio: {}", ex.getMensaje(), ex);
        return buildErrorResponse(HttpStatus.valueOf(ex.getHttpStatus()), ex.getMensaje(), null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        log.error("Error interno - Tipo: {}, Mensaje: {}", ex.getClass().getSimpleName(), ex.getMessage(), ex);
        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Error interno del servidor. Contacte al administrador.",
                null
        );
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(
            HttpStatus status, String mensaje, List<ErrorDetail> errores) {
        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                mensaje,
                errores
        );
        return ResponseEntity.status(status).body(response);
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ErrorResponse {
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private LocalDateTime timestamp;
        private int status;
        private String mensaje;
        private List<ErrorDetail> errores;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ErrorDetail {
        private String campo;
        private String mensaje;
        private String valoresPermitidos;
    }
}
