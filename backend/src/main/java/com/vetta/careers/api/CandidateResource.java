package com.vetta.careers.api;

import com.vetta.careers.domain.CandidateApplication;
import com.vetta.careers.service.CandidateApplicationService;
import com.vetta.careers.service.JobCatalogService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/candidates")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CandidateResource {

    @Inject
    CandidateApplicationService candidateApplicationService;

    @Inject
    JobCatalogService jobCatalogService;

    @GET
    public List<CandidateApplication> list() {
        return candidateApplicationService.listAll();
    }

    @POST
    public Response create(@Valid CandidateApplicationRequest request) {
        if (jobCatalogService.findById(request.getJobId()).isEmpty()) {
            throw new WebApplicationException("Job not found", Response.Status.NOT_FOUND);
        }

        CandidateApplication created = candidateApplicationService.create(request);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }
}
