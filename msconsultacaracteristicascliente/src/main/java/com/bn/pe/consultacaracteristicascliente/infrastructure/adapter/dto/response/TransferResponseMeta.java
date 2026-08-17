package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferResponseMeta {

    // Campos de identificación y control
    @JsonProperty("tsId")
    private String B001;                                // B001 - 4 caracteres
    @JsonProperty("tsFecha")
    private String B002;                                // B002 - 10 caracteres (DD/MM/AAAA)
    @JsonProperty("tsHora")
    private String B003;                                // B003 - 8 caracteres (HH:MM:SS)
    @JsonProperty("tsCtrans")
    private String B004;                                // B004 - 4 caracteres
    @JsonProperty("tsCcanal")
    private String B005;                                // B005 - 3 caracteres
    @JsonProperty("tsAtrans")
    private String B006;                                // B006 - 30 caracteres
    @JsonProperty("tsSecuencia")
    private String B012;                                // B012 - 7 numérico

    // Códigos de retorno
    @JsonProperty("tsRcGen")
    private String B013;                                // B013 - 2 numérico (00=SUCCESS, 10=ERROR)
    @JsonProperty("tsAmnemonicoApl")
    private String B014;                                // B014 - 2 caracteres
    @JsonProperty("tsRc")
    private String B015;                                // B015 - 4 caracteres
    @JsonProperty("tsAmensajeDetalle")
    private String B017;                                // B017 - 40 caracteres
    @JsonProperty("tsAmensajeGeneral")
    private String B018;                                // B018 - 40 caracteres
    
}
