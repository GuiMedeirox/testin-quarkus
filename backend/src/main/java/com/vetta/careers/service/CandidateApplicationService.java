package com.vetta.careers.service;

import com.vetta.careers.api.CandidateApplicationRequest;
import com.vetta.careers.domain.CandidateApplication;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class CandidateApplicationService {

    private final AtomicLong sequence = new AtomicLong(1);
    private final CopyOnWriteArrayList<CandidateApplication> applications = new CopyOnWriteArrayList<>();

    public List<CandidateApplication> listAll() {
        return List.copyOf(applications);
    }

    public CandidateApplication create(CandidateApplicationRequest request) {
        CandidateApplication application = new CandidateApplication(
                sequence.getAndIncrement(),
                request.getJobId(),
                request.getName(),
                request.getEmail(),
                request.getGithubUrl(),
                request.getCoverLetter(),
                Instant.now().toString()
        );

        applications.add(application);
        return application;
    }
}
