package com.pragma.report_api.infrastructure.webclient.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient bootcampWebClient(
            @Value("${adapters.restconsumer.bootcamp.url}") String bootcampBaseUrl
    ) {
        return WebClient.builder()
                .baseUrl(bootcampBaseUrl)
                .build();
    }
}