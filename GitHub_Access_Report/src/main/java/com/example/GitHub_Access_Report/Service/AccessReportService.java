package com.example.GitHub_Access_Report.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.GitHub_Access_Report.ClientLayer.GitHubClient;
import com.example.GitHub_Access_Report.DTO.AccessReportDTO;

import reactor.core.publisher.Mono;

@Service
public class AccessReportService {

    private final GitHubClient gitHubClient;

    @Value("${github.org}")
    private String org;

    public AccessReportService(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    public Mono<List<AccessReportDTO>> generateAccessReport() {

        Map<String, List<String>> userRepoMap = new ConcurrentHashMap<>();

        return gitHubClient.getRepositories()
                .flatMap(repo ->
                        gitHubClient.getCollaborators(repo.getName())
                                .doOnNext(collaborator ->
                                        userRepoMap
                                                .computeIfAbsent(
                                                        collaborator.getLogin(),
                                                        k -> new ArrayList<>()
                                                )
                                                .add(repo.getName())
                                )
                )
                .onErrorResume(ex -> Mono.error(
                        new RuntimeException("Error while fetching GitHub data", ex)
                ))
                .then(Mono.fromSupplier(() ->
                        userRepoMap.entrySet()
                                .stream()
                                .map(entry ->
                                        AccessReportDTO.builder()
                                                .user(entry.getKey())
                                                .repositories(entry.getValue())
                                                .build()
                                )
                                .toList()
                ));
    }
}
