package com.vetta.careers.service;

import com.vetta.careers.domain.JobPosting;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class JobCatalogService {

    private final List<JobPosting> jobs = List.of(
            new JobPosting(
                    1L,
                    "Desenvolvedor Full Stack Java + Angular",
                    "Remoto/Brasil",
                    "Pleno",
                    List.of("Java 11+", "Quarkus", "Angular 12", "Git", "PL/SQL"),
                    "Atuacao em APIs robustas com Quarkus e interfaces dinamicas em Angular."
            ),
            new JobPosting(
                    2L,
                    "Engenheiro de Software Backend",
                    "Hibrido - Sao Paulo/SP",
                    "Senior",
                    List.of("Java", "Quarkus", "Mensageria", "Performance"),
                    "Foco em performance, escalabilidade e observabilidade de servicos."
            )
    );

    public List<JobPosting> listAll() {
        return jobs;
    }

    public Optional<JobPosting> findById(Long id) {
        return jobs.stream().filter(job -> job.getId().equals(id)).findFirst();
    }
}
