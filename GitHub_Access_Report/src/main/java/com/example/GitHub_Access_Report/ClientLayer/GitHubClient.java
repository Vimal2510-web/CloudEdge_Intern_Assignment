package com.example.GitHub_Access_Report.ClientLayer;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.GitHub_Access_Report.Config.GitHubConfig;
import com.example.GitHub_Access_Report.DTO.CollaboratorDTO;
import com.example.GitHub_Access_Report.DTO.RepositoryDTO;

import reactor.core.publisher.Flux;

@Component
public class GitHubClient {
	
	private final WebClient webClient ;
	private final GitHubConfig gitHubConfig;
	
	public GitHubClient(WebClient webClient, GitHubConfig gitHubConfig) {
		this.webClient = webClient;
		this.gitHubConfig = gitHubConfig;
	}
	
	public Flux<RepositoryDTO> getRepositories(){
		return webClient.get()
				.uri("/orgs/{org}/repos", gitHubConfig.getOrg())
				.retrieve()
				.bodyToFlux(RepositoryDTO.class);
	}
	
	public Flux<CollaboratorDTO> getCollaborators(String repo){

	    return webClient.get()
	            .uri("/repos/{org}/{repo}/collaborators",
	                    gitHubConfig.getOrg(),
	                    repo)
	            .retrieve()
	            .bodyToFlux(CollaboratorDTO.class);

	}

}
