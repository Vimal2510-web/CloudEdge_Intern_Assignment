package com.example.GitHub_Access_Report.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    private final GitHubConfig gitHubConfig;

    public WebClientConfig(GitHubConfig gitHubConfig) {
        this.gitHubConfig = gitHubConfig;
    }

    @Bean
    public WebClient webClient() {

        return WebClient.builder()
                .baseUrl(gitHubConfig.getBaseUrl())
                .defaultHeader("Authorization",
                        "Bearer " + gitHubConfig.getToken())
                .defaultHeader("Accept",
                        "application/vnd.github+json")
                .build();
    }
}