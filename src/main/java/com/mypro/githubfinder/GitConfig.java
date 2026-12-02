package com.mypro.githubfinder;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class GitConfig {

    @Value("${GITHUB_TOKEN:}")
    private String githubToken;

    @Bean
    public RestClient restClient() {

        return RestClient.builder()
                .baseUrl("https://api.github.com/users")
                .defaultHeaders(headers -> {
                    if (!githubToken.isBlank()) {
                        headers.setBearerAuth(githubToken);
                    }
                })
                .build();
    }
}