package com.campushire.mapper;

import com.campushire.dto.JobRequest;
import com.campushire.dto.JobResponse;
import com.campushire.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {

    public Job toEntity(JobRequest request) {
        Job job = new Job();
        copy(request, job);
        return job;
    }

    public void copy(JobRequest request, Job job) {                  
        job.setTitle(request.title());
        job.setCompany(request.company());
        job.setLocation(request.location());
        job.setSalaryLpa(request.salaryLpa());
    }

    public JobResponse toResponse(Job job) {
        return new JobResponse(job.getId(), job.getTitle(), job.getCompany(),
                job.getLocation(), job.getSalaryLpa(),
                job.getStatus(), job.getCreatedAt(), job.getUpdatedAt());
    }
}