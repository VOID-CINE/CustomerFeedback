package com.void_cine.customer_feedback_service.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${LostItemUrl.url:http://localhost:8086}")
    private String LostItemUrl;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(LostItemUrl)
                .build();
    }
}