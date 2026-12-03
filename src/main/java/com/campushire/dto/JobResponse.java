package com.campushire.dto;

import com.campushire.entity.JobStatus;
import org.springframework.hateoas.server.core.Relation;

import java.time.Instant;

@Relation(itemRelation = "job", collectionRelation = "jobs")
public record JobResponse(Long id, String title, String company, String location, double salaryLpa,
                          JobStatus status, Instant createdAt, Instant updatedAt) {
}
