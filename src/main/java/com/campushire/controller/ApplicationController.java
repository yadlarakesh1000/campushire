package com.campushire.controller;

import com.campushire.dto.ApplicationCountResponse;
import com.campushire.dto.ApplicationRequest;
import com.campushire.dto.ApplicationResponse;
import com.campushire.dto.PageResponse;
import com.campushire.service.JobApplicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class ApplicationController {

    private final JobApplicationService jobApplicationService;

    public ApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    @PostMapping(value = "/api/students/{studentId}/applications", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse apply(@PathVariable Long studentId,                  // ①
                                     @Valid @RequestBody ApplicationRequest request) {
        return jobApplicationService.apply(studentId, request.jobId());
    }

    @GetMapping("/api/students/{studentId}/applications")
    public List<ApplicationResponse> getForStudent(@PathVariable @Positive Long studentId) {
        return jobApplicationService.getForStudent(studentId);
    }

    @DeleteMapping("/api/students/{studentId}/applications/{applicationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void withdraw(@PathVariable @Positive Long studentId, @PathVariable @Positive Long applicationId) {
        jobApplicationService.withdraw(studentId, applicationId);
    }

    @GetMapping({"/api/jobs/{jobId}/applications", "/api/v1/jobs/{jobId}/applications"})   // ②
    public PageResponse<ApplicationResponse> getForJob(
            @PathVariable @Positive Long jobId,
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return PageResponse.from(jobApplicationService.getForJob(jobId, pageable));
    }
    @GetMapping({"/api/jobs/{jobId}/applications/count", "/api/v1/jobs/{jobId}/applications/count"})
    public ApplicationCountResponse countForJob(@PathVariable @Positive Long jobId) {
        return jobApplicationService.countForJob(jobId);
    }

    @GetMapping({"/api/jobs/{jobId}/applications/shortlist", "/api/v1/jobs/{jobId}/applications/shortlist"})
    public PageResponse<ApplicationResponse> getShortlist(
            @PathVariable @Positive Long jobId,
            @RequestParam @DecimalMin("0.0") @DecimalMax("10.0") double minCgpa,
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return PageResponse.from(jobApplicationService.getShortlist(jobId, minCgpa, pageable));
    }
}