package com.vetta.careers.domain;

public class CandidateApplication {
    private final Long id;
    private final Long jobId;
    private final String name;
    private final String email;
    private final String githubUrl;
    private final String coverLetter;
    private final String appliedAt;

    public CandidateApplication(
            Long id,
            Long jobId,
            String name,
            String email,
            String githubUrl,
            String coverLetter,
            String appliedAt) {
        this.id = id;
        this.jobId = jobId;
        this.name = name;
        this.email = email;
        this.githubUrl = githubUrl;
        this.coverLetter = coverLetter;
        this.appliedAt = appliedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getJobId() {
        return jobId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public String getAppliedAt() {
        return appliedAt;
    }
}
