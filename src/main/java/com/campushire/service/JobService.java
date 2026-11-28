package com.campushire.service;

import com.campushire.config.CampusHireProperties;
import com.campushire.dto.JobRequest;
import com.campushire.dto.JobResponse;
import com.campushire.entity.Job;
import com.campushire.mapper.JobMapper;
import com.campushire.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobMapper jobMapper;
    private final CampusHireProperties properties;
    private final JobRepository jobRepository;
    
    public JobService(JobRepository jobRepository, JobMapper jobMapper,CampusHireProperties properties) {
        this.jobRepository = jobRepository;
        this.properties=properties;
        this.jobMapper=jobMapper;
    }

    private List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public JobResponse getJobById(Long id) {
        return jobRepository.findById(id).map(jobMapper::toResponse).orElse(null);
    }

    public JobResponse createJob(JobRequest request) {
        Job saved = jobRepository.save(jobMapper.toEntity(request));
        return jobMapper.toResponse(saved);
    }

    public JobResponse updateJob(Long id, JobRequest request) {
    Job job = jobRepository.findById(id).orElse(null);                          // ③
    if (job == null) {
        return null;
    }
    jobMapper.copy(request, job);
    return jobMapper.toResponse(jobRepository.save(job));
}

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
    public List<Job> getFeaturedJobs(){
         return getAllJobs().stream().filter(job -> properties.featuredCompanies().contains(job.getCompany())).filter(job -> job.getSalaryLpa() >= properties.minSalaryLpa()).toList();

    }
    public JobResponse updateSalary(Long id,double salaryLpa){
        Job job = jobRepository.findById(id).orElse(null);
        if(job==null) return null;
        
        job.setSalaryLpa(salaryLpa);
        Job saved = jobRepository.save(job);
        
     return jobMapper.toResponse(saved);
    }
    public List<Job> searchJobs(String location,double minSalary){
          return getAllJobs().stream().filter(job->location==null || location.equalsIgnoreCase(job.getLocation())).
          filter(job->job.getSalaryLpa()>=minSalary).toList();
    }
}
