package com.bn.pe.consultacaracteristicascliente.infrastructure.config;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Configuration
public class WebClientConfig {

    public static final int VALUE_TIME = 15000;

    @Bean
    public WebClient webClient() {
        HttpClient httpClient = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, VALUE_TIME)
                .responseTimeout(Duration.ofMillis(VALUE_TIME))
                .doOnConnected(conn ->
                        conn.addHandlerLast(new ReadTimeoutHandler(VALUE_TIME, TimeUnit.MILLISECONDS))
                                .addHandlerLast(new WriteTimeoutHandler(VALUE_TIME, TimeUnit.MILLISECONDS)));

        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }

}
