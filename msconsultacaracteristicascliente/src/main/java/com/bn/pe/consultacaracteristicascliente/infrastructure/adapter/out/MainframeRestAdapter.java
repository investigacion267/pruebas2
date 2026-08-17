package com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.out;

import com.bn.pe.consultacaracteristicascliente.application.port.out.GatewayRestPort;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.requestcics.NCMI9999Request;
import com.bn.pe.consultacaracteristicascliente.infrastructure.adapter.mapper.mainframecics.responsecics.NCMI9999Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Slf4j
@Component
public class MainframeRestAdapter implements GatewayRestPort {

    @Value("${cicsRestUrl.gateway.url}")
    private String restUrl;

    private final WebClient webClient;


    public MainframeRestAdapter(WebClient webClient) {
        this.webClient = webClient;
    }


    @Override
    public Mono<NCMI9999Response> enviarTramaConsulta(NCMI9999Request request) {
        log.info("📤 Iniciando llamada REST reactiva al Adaptador");

        return webClient.post()
                .uri(restUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatus::isError, response ->
                        response.bodyToMono(String.class)
                                .flatMap(errorBody -> {
                                    log.error("❌ Error del Adaptador: {}", errorBody);
                                    return Mono.error(new RuntimeException("Error en Adaptador REST"));
                                })
                )
                .bodyToMono(NCMI9999Response.class)
                .doOnSuccess(res -> log.info("✅ Respuesta recibida exitosamente del Adaptador"))
                .doOnError(error -> log.error("💥 Fallo crítico en la comunicación REST: {}", error.getMessage()));
    }
}
