package com.bn.pe.consultacaracteristicascliente.application.port.out;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.ElementoB099;

import java.util.List;

/**
 * Puerto de salida para parsear campos B099 del mainframe
 */
public interface B099ParserPort {

    /**
     * Parsea una cadena en formato B099 a una lista de elementos estructurados
     *
     * @param rawValue valor en formato crudo del campo B099
     * @return lista de elementos parseados
     */
    List<ElementoB099> parse(String rawValue);
}
