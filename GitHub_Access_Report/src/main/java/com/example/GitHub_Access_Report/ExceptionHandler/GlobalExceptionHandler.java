package com.example.GitHub_Access_Report.ExceptionHandler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity<String> handleGitHubError(WebClientResponseException ex){
		return ResponseEntity
				.status(ex.getStatusCode())
				.body("GitHub API error : " + ex.getMessage());
	}

}
