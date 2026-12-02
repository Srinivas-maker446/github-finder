package com.mypro.githubfinder;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class GitConfig {

    @Bean
    public RestClient restClient(){
        return RestClient.builder()
                .baseUrl("https://api.github.com/users")
                .build();
    }
}
