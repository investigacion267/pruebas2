package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.responsecics;

import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.Webs;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NCMI9999OperationResponse {
    private Webs webs;
}
