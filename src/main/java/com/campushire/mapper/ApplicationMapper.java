package com.campushire.mapper;

import com.campushire.dto.ApplicationResponse;
import com.campushire.dto.JobSummary;
import com.campushire.dto.StudentSummary;
import com.campushire.entity.Application;
import com.campushire.entity.Job;
import com.campushire.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class ApplicationMapper {

    public ApplicationResponse toResponse(Application application) {
        Job job = application.getJob();
        Student student = application.getStudent();
        return new ApplicationResponse(application.getId(), application.getStatus(), application.getCreatedAt(),
                new JobSummary(job.getId(), job.getTitle(), job.getCompany()),      
                new StudentSummary(student.getId(), student.getName()));
    }
}