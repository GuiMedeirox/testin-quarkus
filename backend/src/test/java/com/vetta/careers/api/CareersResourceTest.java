package com.vetta.careers.api;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;

@QuarkusTest
class CareersResourceTest {

    @Test
    void shouldReturnHealth() {
        given()
                .when().get("/api/health")
                .then()
                .statusCode(200)
                .body("status", equalTo("UP"))
                .body("service", equalTo("vetta-careers-api"));
    }

    @Test
    void shouldListJobs() {
        given()
                .when().get("/api/jobs")
                .then()
                .statusCode(200)
                .body("size()", greaterThanOrEqualTo(1))
                .body("[0].title", equalTo("Desenvolvedor Full Stack Java + Angular"));
    }

    @Test
    void shouldCreateCandidateApplication() {
        String payload = """
                {
                  "jobId": 1,
                  "name": "Guilherme Silva",
                  "email": "guilherme@vetta.dev",
                  "githubUrl": "https://github.com/guilherme",
                  "coverLetter": "Tenho experiencia com Java, Quarkus e Angular e quero contribuir com o time."
                }
                """;

        given()
                .contentType("application/json")
                .body(payload)
                .when().post("/api/candidates")
                .then()
                .statusCode(201)
                .body("id", equalTo(1))
                .body("jobId", equalTo(1))
                .body("email", equalTo("guilherme@vetta.dev"));
    }
}
