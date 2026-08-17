package com.bn.pe.consultacaracteristicascliente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.reactive.config.EnableWebFlux;

/**
 * Microservicio de Consultas al Mainframe (ms-rancher-card)
 *
 * Responsabilidades:
 * - Consultar por tarjeta
 *
 * Este es un servicio EXPUESTO y cunsumido por otros microservicios.
 */
@EnableWebFlux
@SpringBootApplication
public class
MsConsultaCaracteristicasClienteApplication {

	public static void main(String[] args) {
        SpringApplication.run(MsConsultaCaracteristicasClienteApplication.class, args);
	}

}
