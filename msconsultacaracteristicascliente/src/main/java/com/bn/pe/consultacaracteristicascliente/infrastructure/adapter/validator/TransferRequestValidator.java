package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator;

import com.bn.pe.consultacaracteristicascliente.domain.exception.GlobalExceptionHandler.ErrorDetail;
import com.bn.pe.consultacaracteristicascliente.domain.exception.ValidationException;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.TransferRequestDTO;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.request.TransferRequestDTOEnums.*;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy.AllowedValuesValidationStrategy;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy.EnumValidationStrategy;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.validator.strategy.RequiredFieldValidationStrategy;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Validador para TransferRequestDTO usando estrategias de validación.
 * Permite agregar nuevas validaciones sin modificar la clase (OCP).
 */
@Component
public class TransferRequestValidator {

    private static final List<String> CANALES_PERMITIDOS = Arrays.asList("SMP", "WEB");
    private final RequiredFieldValidationStrategy requiredFieldStrategy;
    private final AllowedValuesValidationStrategy canalValidationStrategy;
    private final EnumValidationStrategy<TipoDeDocumento> tipoDocumentoStrategy;

    public TransferRequestValidator() {
        this.requiredFieldStrategy = new RequiredFieldValidationStrategy();
        this.canalValidationStrategy = new AllowedValuesValidationStrategy(CANALES_PERMITIDOS);
        this.tipoDocumentoStrategy = new EnumValidationStrategy<>(
                TipoDeDocumento::fromString,
                TipoDeDocumento.getValoresPermitidos()
        );
    }

    /**
     * Valida el DTO de forma reactiva y lanza ValidationException si hay errores
     *
     * @param dto objeto a validar
     * @return Mono con el DTO validado
     */
    public Mono<TransferRequestDTO> validateReactive(TransferRequestDTO dto) {
        List<ErrorDetail> errores = validate(dto);

        if (!errores.isEmpty()) {
            return Mono.error(new ValidationException(errores));
        }
        transformarValoresEnum(dto);
        return Mono.just(dto);
    }

    /**
     * Ejecuta todas las validaciones sobre el DTO
     *
     * @param dto objeto a validar
     * @return lista de errores encontrados (vacía si no hay errores)
     */
    public List<ErrorDetail> validate(TransferRequestDTO dto) {
        List<ErrorDetail> errores = new ArrayList<>();

        // Validar número de documento (requerido)
        requiredFieldStrategy.validate(dto.getNroDeDocumento(), "nroDeDocumento")
                .ifPresent(errores::add);

        // Validar canal (valores permitidos)
        canalValidationStrategy.validate(dto.getCcanal(), "ccanal")
                .ifPresent(errores::add);

        // Validar tipo de documento (enum)
        tipoDocumentoStrategy.validate(dto.getTipoDeDocumento(), "tipoDeDocumento")
                .ifPresent(errores::add);

        return errores;
    }

    /**
     * Transforma los valores enum del DTO a sus códigos correspondientes
     *
     * @param dto objeto a transformar
     */
    private void transformarValoresEnum(TransferRequestDTO dto) {
        TipoDeDocumento.fromString(dto.getTipoDeDocumento())
                .ifPresent(tipo -> dto.setTipoDeDocumento(tipo.getCodigo()));
    }
}
