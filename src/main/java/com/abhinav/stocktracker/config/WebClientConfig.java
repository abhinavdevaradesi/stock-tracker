package com.abhinav.stocktracker.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.reactive.function.client.WebClient;

@Profile("!mock")
@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(@Value("${alpha.vantage.base.url}") String baseUrl) {
        return WebClient.builder().baseUrl(baseUrl).build();
    }
}
