package com.campushire.controller;
import com.campushire.config.CampusHireProperties;
import com.campushire.dto.JobResponseV2;
import com.campushire.mapper.JobMapper;
import com.campushire.service.JobService;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/api/v2/jobs")
public class JobV2Controller {
    private final JobService jobService;
    private final JobMapper jobMapper;
    private final CampusHireProperties properties;
    public JobV2Controller(JobService jobService, JobMapper jobMapper, CampusHireProperties properties) {
        this.jobService = jobService;
        this.jobMapper = jobMapper;
        this.properties = properties;
    }
    @GetMapping
    public List<JobResponseV2> getJobs(@RequestParam(required = false) String location,
                                       @RequestParam(defaultValue = "0") @PositiveOrZero double minSalary) {
        return jobService.searchJobs(location, minSalary).stream()
                .map(jobMapper::toResponse)
                .map(job -> JobResponseV2.from(job, properties.currency()))
                .toList();
    }
    @GetMapping("/{id}")
    public JobResponseV2 getJobById(@PathVariable @Positive Long id) {
        return JobResponseV2.from(jobService.getJobById(id), properties.currency());
    }
}