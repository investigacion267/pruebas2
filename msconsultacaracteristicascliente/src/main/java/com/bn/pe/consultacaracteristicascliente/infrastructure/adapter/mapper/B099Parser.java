package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper;

import com.bn.pe.consultacaracteristicascliente.application.port.out.B099ParserPort;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response.ElementoB099;
import com.bn.pe.consultacaracteristicascliente.infrastructure.config.TramaConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Parser especializado para el campo B099 del mainframe.
 * Convierte una cadena delimitada en una lista de elementos estructurados.
 */
@Component
@Slf4j
public class B099Parser implements B099ParserPort {

    @Override
    public List<ElementoB099> parse(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return Collections.emptyList();
        }
        rawValue = rawValue.stripTrailing();
        List<ElementoB099> result = new ArrayList<>();
        int totalLength = rawValue.length();
        for (int offset = 0; offset + TramaConstants.B099.ATTR_FINAL_END <= totalLength; offset += TramaConstants.B099.ATTR_FINAL_END + 1) {
            String block = rawValue.substring(offset, offset + TramaConstants.B099.ATTR_FINAL_END); // sin el +1
            result.add(parseElement(block));
        }
        return result;
    }

    private ElementoB099 parseElement(String element) {
        return new ElementoB099(
                //Segmento de Cuenta
                element.substring(0, TramaConstants.B099.ATTR_A_END).trim(),
                //Nro de Cuenta
                element.substring(TramaConstants.B099.ATTR_A_END+7, TramaConstants.B099.ATTR_B_END).trim(),
                //Saldo disponible
                element.substring(TramaConstants.B099.ATTR_B_END, TramaConstants.B099.ATTR_C_END).trim(),
                //Codigo de cuenta
                element.substring(TramaConstants.B099.ATTR_C_END, TramaConstants.B099.ATTR_D_END).trim(),
                //Fecha de afiliacion
                element.substring(TramaConstants.B099.ATTR_D_END, TramaConstants.B099.ATTR_E_END).trim(),
                //Nro de tarjeta
                element.substring(TramaConstants.B099.ATTR_E_END, TramaConstants.B099.ATTR_F_END).trim(),
                //Tipo de tarjeta
                element.substring(TramaConstants.B099.ATTR_F_END, TramaConstants.B099.ATTR_G_END).trim(),
                //Divisa ISO
                element.substring(TramaConstants.B099.ATTR_G_END, TramaConstants.B099.ATTR_H_END).trim()
                //element.substring(TramaConstants.B099.ATTR_D_END).trim()
        );
    }
}
