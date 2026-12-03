package com.campushire.controller;

import com.campushire.dto.JobRequest;
import com.campushire.dto.JobResponse;
import com.campushire.dto.JobStatsResponse;
import com.campushire.dto.PageResponse;
import com.campushire.dto.SalaryUpdateRequest;
import com.campushire.entity.Job;
import com.campushire.service.JobService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;






@RestController
@RequestMapping({"/api/jobs","api/v1/jobs"})
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }
   
    @GetMapping("/featured")
    public List<JobResponse> getFeaturedJobs() {
         return  jobService.getFeaturedJobs();
    }
    @GetMapping("/top-paid")
    public List<JobResponse> getTopPaidJobs(@RequestParam(defaultValue = "3")
      @Positive @Max(50) int limit) {
        return  jobService.getTopPaidJobs(limit);
    }
    
    @GetMapping
    public List<Job> getJobs(@RequestParam(required=false)String location,
                            @RequestParam (defaultValue = "0") @PositiveOrZero double minSalary){
                                return jobService.searchJobs(location, minSalary);
                            }
    
    
   @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJobById(@PathVariable @Positive  Long id) {
        JobResponse job = jobService.getJobById(id);
        if (job == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(job);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<JobResponse> createJob(@RequestBody @Valid JobRequest job) {
        JobResponse saved = jobService.createJob(job);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.id()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping(value = "/{id}",consumes=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<JobResponse> updateJob(@PathVariable Long id, @RequestBody @Valid  JobRequest job) {
        JobResponse updated = jobService.updateJob(id, job);
        if(updated==null){
          return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}/close")
    public JobResponse closeJob(@PathVariable @Positive Long id) {
        return jobService.closeJob(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping(value = "/{id}/salary",consumes = MediaType.APPLICATION_JSON_VALUE)
     public ResponseEntity<JobResponse> updateSalary(@PathVariable Long id,@RequestBody @Valid SalaryUpdateRequest request ){
      JobResponse response = jobService.updateSalary(id, request.salaryLpa());
      if(response==null){
        return ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(response);
     }
   
     @GetMapping("/paged") 
    public PageResponse<JobResponse> getJobsPage(
            @RequestParam(defaultValue = "0") @PositiveOrZero double minSalary, 
            @PageableDefault(size = 5, sort = "id") Pageable pageable) { 
        return PageResponse.from(jobService.getJobsPage(minSalary, pageable));
    }
        @GetMapping("/stats")
        public JobStatsResponse getJobStats() {
            return jobService.getStats();
        }
        @GetMapping("/latest")                                                  
    public List<JobResponse> getLatestOpenJobs() {
        return jobService.getLatestOpenJobs();
    }

    @GetMapping("/search")
    public PageResponse<JobResponse> searchOpenJobs(
            @RequestParam @NotBlank String keyword,                        
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return PageResponse.from(jobService.searchOpenJobs(keyword, pageable));
    }
        
}
