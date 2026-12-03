package com.campushire.dto;

import com.campushire.entity.ApplicationStatus;

import java.time.Instant;

public record ApplicationResponse(Long id, ApplicationStatus status, Instant appliedAt,
                                  JobSummary job, StudentSummary student) {
}