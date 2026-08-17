package com.bn.pe.consultacaracteristicascliente.infrastructure.config;

import lombok.Getter;

/**
 * Configuración de campos de la trama según estructura proporcionada en excel
 */
public class TramaFieldConfig {

    // Delimitadores
    public static final String DELIM_NUM = "~";
    public static final String DELIM_ALF = "@";
    public static final String DELIM_FIN = "!";

    // Valores fijos del header
    public static final String CTRANS_DESP = "WA01";
    public static final String CCANAL = "WEB";
    public static final String CTRANSID = "2509";
    public static final String CUSERID = "0000";
    public static final String CSUPERVID = "0000";
    public static final String CLOG_TRSQ = "0";
    public static final String CCAUSAL = "WEB";
    public static final String CLOG_EXTOR = "0000000";
    public static final String FILLER_18 = "                  "; // 18 espacios
    public static final String FILLER_3 = "   "; // 3 espacios
    public static final String CAMPO_NUM_ZERO = "000000000000000"; // 15 ceros
    public static final String CAMPO_ALF_SPACE = "                              "; // 30 espacios

    /**
     * Enum con metadata de cada campo de la trama
     */
    @Getter
    public enum RequestField {
        // Header fijo
        CTRANS_DESP(1, 4, FieldType.FIXED, "CTRANS_DESP"),
        CCANAL(5, 3, FieldType.FIXED, "CCANAL"),
        CTRANSID(8, 4, FieldType.FIXED, "CTRANSID"),
        CUSERID(12, 4, FieldType.FIXED, "CUSERID"),
        CSUPERVID(16, 4, FieldType.FIXED, "CSUPERVID"),
        CLOG_TRSR(20, 6, FieldType.DYNAMIC, null), // HHMMSS
        CLOG_TRSQ(26, 1, FieldType.FIXED, "CLOG_TRSQ"),
        CCAUSAL(27, 3, FieldType.FIXED, "CCAUSAL"),
        HTERM(30, 6, FieldType.DYNAMIC, null), // HHMMSS
        FTERM(36, 8, FieldType.DYNAMIC, null), // AAAAMMDD
        CLOG_EXTOR(44, 7, FieldType.FIXED, "CLOG_EXTOR"),
        DELIM_NUM_1(51, 1, FieldType.FIXED, DELIM_NUM),
        DELIM_ALF_1(52, 1, FieldType.FIXED, DELIM_ALF),
        FILLER_1(53, 18, FieldType.FIXED, FILLER_18),

        // Campos variables con delimitadores
        IMPORTE_REFERENCIAL_SOLES(71, 15, FieldType.NUMERIC, null),
        DEL_NUM_2(86, 1, FieldType.FIXED, DELIM_NUM),
        TIPO_DE_TRANSFERENCIA(87, 15, FieldType.NUMERIC, null),
        DEL_NUM_3(102, 1, FieldType.FIXED, DELIM_NUM),
        TIPO_DE_DOCUMENTO_ORIGEN(103, 15, FieldType.NUMERIC, null),
        DEL_NUM_4(118, 1, FieldType.FIXED, DELIM_NUM),
        CODIGO_DE_TXN(119, 15, FieldType.NUMERIC, null),
        DEL_NUM_5(134, 1, FieldType.FIXED, DELIM_NUM),
        TIPO_DE_AFECTACION(135, 15, FieldType.NUMERIC, null),
        DEL_NUM_6(150, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_1(151, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_7(166, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_2(167, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_8(182, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_3(183, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_9(198, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_4(199, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_10(214, 1, FieldType.FIXED, DELIM_NUM),
        CODIGO_DE_CUENTA_ORIGEN(215, 15, FieldType.NUMERIC, null),
        DEL_NUM_11(230, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_5(231, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_12(246, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_6(247, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_13(262, 1, FieldType.FIXED, DELIM_NUM),
        NUM_CELULAR_CLIENTE_ORIGEN(263, 15, FieldType.NUMERIC, null),
        DEL_NUM_14(278, 1, FieldType.FIXED, DELIM_NUM),
        NUM_CELULAR_CLIENTE_BENEFICIARIO(279, 15, FieldType.NUMERIC, null),
        DEL_NUM_15(294, 1, FieldType.FIXED, DELIM_NUM),

        // Campos numéricos fijos (B042 - B056)
        CAMPO_NUM_7(295, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_16(310, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_8(311, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_17(326, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_9(327, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_18(342, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_10(343, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_19(358, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_11(359, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_20(374, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_12(375, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_21(390, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_13(391, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_22(406, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_14(407, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_23(422, 1, FieldType.FIXED, DELIM_NUM),

        // B058 - B071
        CAMPO_NUM_15(423, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_24(438, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_16(439, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_25(454, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_17(455, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_26(470, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_18(471, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_27(486, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_19(487, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_28(502, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_20(503, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_29(518, 1, FieldType.FIXED, DELIM_NUM),
        CAMPO_NUM_21(519, 15, FieldType.FIXED, CAMPO_NUM_ZERO),
        DEL_NUM_30(534, 1, FieldType.FIXED, DELIM_NUM),

        // B072 - Campos alfanuméricos
        IDENTIFICADOR_DEL_TIPO_DE_CUENTA(535, 15, FieldType.NUMERIC, null),
        DEL_NUM_31(550, 1, FieldType.FIXED, DELIM_NUM),
        PROXY_VALUE_PARTE_1(551, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_1(581, 1, FieldType.FIXED, DELIM_ALF),
        PROXY_VALUE_PARTE_2(582, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_2(612, 1, FieldType.FIXED, DELIM_ALF),
        CUENTA_CCI_ORIGEN(613, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_3(643, 1, FieldType.FIXED, DELIM_ALF),
        CTA_DE_DESTINO(644, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_4(674, 1, FieldType.FIXED, DELIM_ALF),
        MONEDA(675, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_5(705, 1, FieldType.FIXED, DELIM_ALF),
        NRO_DOCUMENTO_ORIGEN(706, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_6(736, 1, FieldType.FIXED, DELIM_ALF),
        CORREO_PARTE_1(737, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_7(767, 1, FieldType.FIXED, DELIM_ALF),
        CORREO_PARTE_2(768, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_8(798, 1, FieldType.FIXED, DELIM_ALF),
        NRO_DOCUMENTO_DESTINO(799, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_9(829, 1, FieldType.FIXED, DELIM_ALF),
        PROXY_VALUE_PARTE_3(830, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_10(860, 1, FieldType.FIXED, DELIM_ALF),
        PROXY_TYPE_PARTE_1(861, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_11(891, 1, FieldType.FIXED, DELIM_ALF),
        NRO_TARJETA_ORIGEN(892, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_12(922, 1, FieldType.FIXED, DELIM_ALF),
        RUTEO_1(923, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_13(953, 1, FieldType.FIXED, DELIM_ALF),
        RUTEO_2(954, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_14(984, 1, FieldType.FIXED, DELIM_ALF),
        PROXY_TYPE_PARTE_2(985, 30, FieldType.ALPHANUMERIC, null),
        DEL_ALF_15(1015, 1, FieldType.FIXED, DELIM_ALF),
        CAMPO_ALF_1(1016, 30, FieldType.FIXED, CAMPO_ALF_SPACE),
        DEL_ALF_16(1046, 1, FieldType.FIXED, DELIM_ALF),
        DELIM_FIN_FIELD(1047, 1, FieldType.FIXED, DELIM_FIN),
        FILLER_FINAL(1048, 3, FieldType.FIXED, FILLER_3);

        private final int position;
        private final int length;
        private final FieldType type;
        private final String fixedValue;

        RequestField(int position, int length, FieldType type, String fixedValue) {
            this.position = position;
            this.length = length;
            this.type = type;
            this.fixedValue = fixedValue;
        }

    }

    /**
     * Enum para definir el tipo de campo
     */
    public enum FieldType {
        FIXED,          // Valor fijo
        NUMERIC,        // Numérico con padding de ceros a la izquierda
        ALPHANUMERIC,   // Alfanumérico con padding de espacios a la derecha
        DYNAMIC         // Dinámico (hora, fecha)
    }

    /**
     * Metadata de campos de respuesta
     */
    @Getter
    public enum ResponseField {
        // Identificación
        B001(1, 4),
        B002(5, 10),
        B003(15, 8),
        B004(23, 4),
        B005(27, 3),
        B006(30, 30),
        B007(60, 3),
        B008(63, 4),
        B009(67, 4),
        B010(71, 4),
        B011(75, 4),
        B012(79, 7),

        // Códigos de retorno
        B013(86, 2),
        B014(88, 2),
        B015(90, 4),
        B016(94, 13),
        B017(107, 40),
        B018(147, 40),
        B019(187, 84),
        B020(271, 100),
        B021(371, 100),
        B022(471, 100),

        // Importes (posición con SIGNO)
        B023(571, 15),
        SIGNO_01(586, 1),
        B025(587, 15),
        SIGNO_02(602, 1),
        B027(603, 15),
        SIGNO_03(618, 1),
        B029(619, 15),
        SIGNO_04(634, 1),
        B031(635, 15),
        SIGNO_05(650, 1),
        B033(651, 15),
        SIGNO_06(666, 1),
        B035(667, 15),
        SIGNO_07(682, 1),
        B037(683, 15),
        SIGNO_08(698, 1),
        B039(699, 15),
        SIGNO_09(714, 1),
        B041(715, 15),
        SIGNO_10(730, 1),
        B043(731, 15),
        SIGNO_11(746, 1),
        B045(747, 15),
        SIGNO_12(762, 1),
        B047(763, 15),
        SIGNO_13(778, 1),
        B049(779, 15),
        SIGNO_14(794, 1),
        B051(795, 15),
        SIGNO_15(810, 1),
        B053(811, 15),
        SIGNO_16(826, 1),
        B055(827, 15),
        SIGNO_17(842, 1),
        B057(843, 15),
        SIGNO_18(858, 1),
        B059(859, 15),
        SIGNO_19(874, 1),
        B061(875, 15),
        SIGNO_20(890, 1),
        B063(891, 15),
        SIGNO_21(906, 1),
        B065(907, 15),
        SIGNO_22(922, 1),
        B067(923, 15),
        SIGNO_23(938, 1),
        B069(939, 15),
        SIGNO_24(954, 1),
        B071(955, 15),
        SIGNO_25(970, 1),
        B073(971, 15),
        SIGNO_26(986, 1),
        B075(987, 15),
        SIGNO_27(1002, 1),
        B077(1003, 15),
        SIGNO_28(1018, 1),
        B079(1019, 15),
        SIGNO_29(1034, 1),
        B081(1035, 15),
        SIGNO_30(1050, 1),

        // Campos alfanuméricos
        B083(1051, 30),
        B084(1081, 30),
        B085(1111, 30),
        B086(1141, 30),
        B087(1171, 30),
        B088(1201, 30),
        B089(1231, 30),
        B090(1261, 30),
        B091(1291, 30),
        B092(1321, 30),
        B093(1351, 30),
        B094(1381, 30),
        B095(1411, 30),
        B096(1441, 30),
        B097(1471, 30),
        B098(1501, 30),
        B099(1531, 1820);

        private final int position;
        private final int length;

        ResponseField(int position, int length) {
            this.position = position;
            this.length = length;
        }
    }
}
