package com.example.GitHub_Access_Report.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public class WebClientResponseException extends RuntimeException {
	
	private final HttpStatus status;

	public WebClientResponseException(HttpStatus status) {
		super();
		this.status = status;
	}
	public HttpStatusCode getStatusCode() {
		return null;
	}

	public String getMessage() {
		return null;
	}

}
