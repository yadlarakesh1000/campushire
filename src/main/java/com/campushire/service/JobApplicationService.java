
package com.campushire.service;

import com.campushire.dto.ApplicationCountResponse;
import com.campushire.dto.ApplicationResponse;
import com.campushire.entity.Application;
import com.campushire.entity.Job;
import com.campushire.entity.JobStatus;
import com.campushire.entity.Student;
import com.campushire.exception.ResourceNotFoundException;
import com.campushire.mapper.ApplicationMapper;
import com.campushire.repository.ApplicationRepository;
import com.campushire.repository.JobRepository;
import com.campushire.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class JobApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;
    private final ApplicationMapper applicationMapper;

    public JobApplicationService(ApplicationRepository applicationRepository, StudentRepository studentRepository,
                                 JobRepository jobRepository, ApplicationMapper applicationMapper) {
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.jobRepository = jobRepository;
        this.applicationMapper = applicationMapper;
    }
     public ApplicationResponse apply(Long studentId, Long jobId) {                 
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job", jobId));
        if (job.getStatus() == JobStatus.CLOSED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Job " + jobId + " is closed");
        }
        if (applicationRepository.existsByStudentIdAndJobId(studentId, jobId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Student " + studentId + " already applied to job " + jobId);
        }
        return applicationMapper.toResponse(applicationRepository.save(new Application(student, job)));
    }

    public List<ApplicationResponse> getForStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student", studentId);
        }
        return applicationRepository.findForStudent(studentId).stream()
                .map(applicationMapper::toResponse)
                .toList();
    }

    public Page<ApplicationResponse> getForJob(Long jobId, Pageable pageable) {
        if (!jobRepository.existsById(jobId)) {
            throw new ResourceNotFoundException("Job", jobId);
        }
        return applicationRepository.findByJobId(jobId, pageable).map(applicationMapper::toResponse);
    }

    @Transactional                                                                  // ②
    public void withdraw(Long studentId, Long applicationId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));
        boolean removed = student.getApplications().removeIf(a -> a.getId().equals(applicationId));   // ③
        if (!removed) {
            throw new ResourceNotFoundException("Application", applicationId);
        }
    }
    public ApplicationCountResponse countForJob(Long jobId) {
        if (!jobRepository.existsById(jobId)) {
            throw new ResourceNotFoundException("Job", jobId);
        }
        return new ApplicationCountResponse(jobId, applicationRepository.countByJobId(jobId));
    }

    public Page<ApplicationResponse> getShortlist(Long jobId, double minCgpa, Pageable pageable) {
        if (!jobRepository.existsById(jobId)) {
            throw new ResourceNotFoundException("Job", jobId);
        }
        return applicationRepository.findByJobIdAndStudentCgpaGreaterThanEqual(jobId, minCgpa, pageable)
                .map(applicationMapper::toResponse);
    }
}