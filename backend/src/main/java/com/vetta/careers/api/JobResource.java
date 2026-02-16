package com.vetta.careers.api;

import com.vetta.careers.domain.JobPosting;
import com.vetta.careers.service.JobCatalogService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/jobs")
@Produces(MediaType.APPLICATION_JSON)
public class JobResource {

    @Inject
    JobCatalogService jobCatalogService;

    @GET
    public List<JobPosting> list() {
        return jobCatalogService.listAll();
    }
}
