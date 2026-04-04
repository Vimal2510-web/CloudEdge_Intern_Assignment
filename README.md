# GitHub Access Report Service
# Project Overview

The GitHub Access Report Service is a SpringBoot application that generates an access report showing which colloborates have access to which repositories inside a GitHub organization.

This service integrates with the GitHub REST API using Spring WebClient (Reactive Programming) and produces structured access reports useful for auditing and security visiblity.

# Features

 - Fetch all repositories from the github organization.
 - Retrieve collaborators for each repository
 - Generate consolidated access reports
 - Uses reactive programming with WebClient
 - Externalized configuration via **application.yml**
 - Global Exception handling for API failures
 - Production- style layered architecture

# Tech Stack

 - Java 17+
 - Spring Boot
 - Spring WebFlux
 - WebClient
 - Maven
 - GitHub REST API

# Project Structure

GitHub_Access_Report 
│ 
├── config 
│ ├── GitHubConfig.java 
│ └── WebClientConfig.java 
│ 
├── controller 
│ └── AccessReportController.java 
│ 
├── service 
│ └── AccessReportService.java 
│ 
├── clientlayer 
│ └── GitHubClient.java 
│ 
├── dto 
│ ├── RepositoryDTO.java 
│ ├── CollaboratorDTO.java 
│ └── AccessReportDTO.java 
│ 
├── exception 
│ └── GlobalExceptionHandler.java
│ └──WebClientResponseException.java
│ 
└── application.yml

# Configuration Setup

Update your application.yml:

server:
  port: 8080

spring:
  application:
    name: GitHub_Access_Report

github:
  base-url: https://api.github.com
  org: repo-access-insights 
  token: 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 

# Generate GitHub Token

Create a token from:

GitHub Settings -> Developer Settings -> Personal Access Token

Required Permissions:

Repository -> Read-only
Organization -> Read-only

# How To Run The Application

Clone the repository:

git clone https://github.com/Vimal2510-web/GitHub_Access_Report.git

Navigate into Project:

cd GitHub_Access_Report

Run Application:

mvn spring-boot:run

Server starts at:

http://localhost:8080

# API EndPoint

Get Access Report;

GET /access-report

Example:

http://localhost:8080/access-report

# Sample Response

[ 
  { 
    "user": "john-doe", 
    "repositories": ["repo1", "repo2"] 
  }, 
  { 
    "user": "alice", 
      "repositories": ["repo3"] 
  } 
]

Error Handling

Handling GitHub API failures such as:

 - Invalid token
 - Unauthorixed Access
 - Organization not found
 - Network issues

Example Response:

GitHub API error : 401 Unauthorized

Architecture Design

This project follows a clean layered architecture:

Controller -> Service -> Client Layer -> GitHub API

Benefits:

 - Maintainability
 - Scalability
 - Seperation of concerns
 - Industry- standard structure

Future Enhancements

Possible improvements:

 - Add caching support
 - Export report as CSV / Excel
 - Add Pagination support
 - Add authentication layer
 - Add unit & integration tests
 - Deploy to cloud (AWS/Azure)

Author

Vimalraj V
Java Backend Developer
  



















