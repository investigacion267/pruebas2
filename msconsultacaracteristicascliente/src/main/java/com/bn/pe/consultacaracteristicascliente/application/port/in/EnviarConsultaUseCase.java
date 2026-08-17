package com.bn.pe.consultacaracteristicascliente.application.port.in;

/**
 * Puerto de entrada para casos de uso de consulta al mainframe.
 * Esta interfaz mantiene compatibilidad con código existente mientras
 * permite la segregación de interfaces (ISP) a través de interfaces más específicas.
 *
 * @see ValidarClienteUseCase
 * @see ObtenerInformacionClienteUseCase
 */
public interface EnviarConsultaUseCase extends ValidarClienteUseCase, ObtenerInformacionClienteUseCase {
    // Esta interfaz combina ambas operaciones para mantener compatibilidad.
    // Los nuevos consumidores deberían usar las interfaces específicas.
}
