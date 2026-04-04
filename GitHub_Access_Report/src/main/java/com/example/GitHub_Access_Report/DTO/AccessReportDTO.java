package com.example.GitHub_Access_Report.DTO;

import java.util.List;

public class AccessReportDTO {

    private String user;
    private List<String> repositories;

    // Default constructor
    public AccessReportDTO() {
    }

    // Parameterized constructor
    public AccessReportDTO(String user, List<String> repositories) {
        this.user = user;
        this.repositories = repositories;
    }

    // Getters
    public String getUser() {
        return user;
    }

    public List<String> getRepositories() {
        return repositories;
    }

    // Setters
    public void setUser(String user) {
        this.user = user;
    }

    public void setRepositories(List<String> repositories) {
        this.repositories = repositories;
    }

    // Builder Pattern (manual replacement for @Builder) --> Because of not using Lombok
    public static class Builder {

        private String user;
        private List<String> repositories;

        public Builder user(String user) {
            this.user = user;
            return this;
        }

        public Builder repositories(List<String> repositories) {
            this.repositories = repositories;
            return this;
        }

        public AccessReportDTO build() {
            return new AccessReportDTO(user, repositories);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    // toString()
    @Override
    public String toString() {
        return "AccessReportDTO{" +
                "user='" + user + '\'' +
                ", repositories=" + repositories +
                '}';
    }
}
