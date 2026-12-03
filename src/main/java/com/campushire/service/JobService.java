package com.campushire.service;

import com.campushire.config.CampusHireProperties;
import com.campushire.dto.JobRequest;
import com.campushire.dto.JobResponse;
import com.campushire.dto.JobStatsResponse;
import com.campushire.entity.Job;
import com.campushire.entity.JobStatus;
import com.campushire.exception.ResourceNotFoundException;
import com.campushire.mapper.JobMapper;
import com.campushire.repository.JobCatalogRepository;
import com.campushire.repository.JobRepository;
import com.campushire.repository.JobStatsRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor 
@Service
public class JobService {
    private  final JobCatalogRepository jobCatalogRepository;
    private final JobStatsRepository jobStatsRepository;
    private final JobMapper jobMapper;
    private final CampusHireProperties properties;
    private final JobRepository jobRepository;
    

    private List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
     public JobStatsResponse getStats() {
        return jobStatsRepository.fetchStats();
    }

    public JobResponse getJobById(Long id) {
        return jobMapper.toResponse(findJob(id));
    }

    public JobResponse createJob(JobRequest request) {
        Job saved = jobRepository.save(jobMapper.toEntity(request));
        return jobMapper.toResponse(saved);
    }

    public JobResponse updateJob(Long id, JobRequest request) {
        Job job = findJob(id);
        jobMapper.copy(request, job);
        return jobMapper.toResponse(jobRepository.save(job));
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
    public List<JobResponse> getFeaturedJobs() {
        return jobRepository.findByCompanyInAndSalaryLpaGreaterThanEqual(
                        properties.featuredCompanies(), properties.minSalaryLpa()).stream()
                .map(jobMapper::toResponse)
                .toList();
    }
     public List<JobResponse> getLatestOpenJobs() {
        return jobRepository.findTop3ByStatusOrderByCreatedAtDescIdDesc(JobStatus.OPEN).stream()
                .map(jobMapper::toResponse)
                .toList();
    }

    public Page<JobResponse> searchOpenJobs(String keyword, Pageable pageable) {
        return jobRepository.findByStatusAndTitleContainingIgnoreCase(JobStatus.OPEN, keyword, pageable)
                .map(jobMapper::toResponse);
    }
    public JobResponse updateSalary(Long id, double salaryLpa) {
        Job job = findJob(id);
        job.setSalaryLpa(salaryLpa);
        return jobMapper.toResponse(jobRepository.save(job));
    }
    public List<Job> searchJobs(String location,double minSalary){
          return getAllJobs().stream().filter(job->location==null || location.equalsIgnoreCase(job.getLocation())).
          filter(job->job.getSalaryLpa()>=minSalary).toList();
    }
    private Job findJob(Long id) {
        return jobRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job", id));
    }
    public  Page<JobResponse> getJobsPage(double minSalary,Pageable pageable){
          return jobRepository.findBySalaryLpaGreaterThanEqual(minSalary, pageable).map(jobMapper::toResponse);
    }
    public List<JobResponse> getTopPaidJobs(int limit){
        PageRequest firstPage = PageRequest.of(0,limit,Sort.by(Sort.Direction.DESC,"salaryLpa"));
        return jobCatalogRepository.findAll(firstPage).
        map(jobMapper::toResponse).getContent();
    }

      public JobResponse closeJob(Long id) {
        Job job = findJob(id);
        job.setStatus(JobStatus.CLOSED);       
        return jobMapper.toResponse(jobRepository.save(job));
    }
}
