package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InformacionClienteResponseData {

    // STRINGS
    @JsonProperty("paisDepartamento")
    private String B020;                                // B020 - X(100) CADENA DE DATOS 1
    @JsonProperty("provinciaDistrito")
    private String B021;                                // B021 - X(100) CADENA DE DATOS 2
    @JsonProperty("referencia")
    private String B022;                                // B022 - X(100) CADENA DE DATOS 3

    // CAMPOS NUMERICOS
    @JsonProperty("numeroCelular")
    private String B023;                                // B023 - 9(15) CAMPO NUMERICO 01
    @JsonProperty("booleanoUsa")
    private String B025;                                // B025 - 9(15) CAMPO NUMERICO 02
    @JsonProperty("booleanoOtrosPaises")
    private String B027;                                // B027 - 9(15) CAMPO NUMERICO 03

    // CAMPOS ALFANUMERICOS
    @JsonProperty("operador")
    private String B083;                                // B083 - X(30) CAMPO ALFANUMERICO 1
    @JsonIgnore//("ocupacion1")
    private String B084;                                // B084 - X(30) CAMPO ALFANUMERICO 2
    @JsonIgnore//("ocupacion2")
    private String B085;                                // B085 - X(30) CAMPO ALFANUMERICO 3
    @JsonIgnore//("lugarTrabajo1")
    private String B086;                                // B086 - X(30) CAMPO ALFANUMERICO 4
    @JsonIgnore//("lugarTrabajo2")
    private String B087;                                // B087 - X(30) CAMPO ALFANUMERICO 5
    @JsonIgnore//("nickname1")
    private String B088;                                // B088 - X(30) CAMPO ALFANUMERICO 6
    @JsonIgnore//("nickname2")
    private String B089;                                // B089 - X(30) CAMPO ALFANUMERICO 7
    @JsonProperty("tipoVia")
    private String B090;                                // B090 - X(30) CAMPO ALFANUMERICO 8
    @JsonProperty("numeroVia")
    private String B091;                                // B091 - X(30) CAMPO ALFANUMERICO 9
    @JsonProperty("bloque")
    private String B092;                                // B092 - X(30) CAMPO ALFANUMERICO 10
    @JsonProperty("manzana")
    private String B093;                                // B093 - X(30) CAMPO ALFANUMERICO 11
    @JsonProperty("lote")
    private String B094;                                // B094 - X(30) CAMPO ALFANUMERICO 12
    @JsonProperty("piso")
    private String B095;                                // B095 - X(30) CAMPO ALFANUMERICO 13
    @JsonProperty("interior")
    private String B096;                                // B096 - X(30) CAMPO ALFANUMERICO 14
    @JsonProperty("numeroIdentificadorUsa")
    private String B097;                                // B097 - X(30) CAMPO ALFANUMERICO 15
    @JsonProperty("numeroIdentificadorOtros")
    private String B098;                                // B098 - X(30) CAMPO ALFANUMERICO 16

    @JsonProperty("email")
    private String B099;                                // B099 - X(2566) FILLER3

    // Campos calculados (concatenados) - SIN validaciones, ya vienen limpios
    @JsonProperty("ocupacion")
    public String getOcupacion() {
        return concatenate(B084, B085);
    }

    @JsonProperty("lugarTrabajo")
    public String getLugarTrabajo() {
        return concatenate(B086, B087);
    }

    @JsonProperty("nickname")
    public String getNickname() {
        return concatenate(B088, B089);
    }

    // Metodo simple de concatenación - valores deben venir validados y limpiados
    private String concatenate(String part1, String part2) {
        if (part1 == null) return null;
        if (part2 == null) return part1;
        return (part1 + part2);
    }
}
