package com.campushire.controller;

import com.campushire.assembler.JobModelAssembler;
import com.campushire.dto.JobResponse;
import com.campushire.mapper.JobMapper;
import com.campushire.service.JobService;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Hidden
@RestController
@RequestMapping(value = {"/api/jobs", "/api/v1/jobs"}, produces = MediaTypes.HAL_JSON_VALUE)
public class JobHalController {

    private final JobService jobService;
    private final JobMapper jobMapper;
    private final JobModelAssembler assembler;

    public JobHalController(JobService jobService, JobModelAssembler assembler,JobMapper jobMapper) {
        this.jobService = jobService;
        this.assembler = assembler;
        this.jobMapper= jobMapper;
    }

    @GetMapping("/{id}")
    public EntityModel<JobResponse> getJob(@PathVariable @Positive Long id) {
        return assembler.toModel(jobService.getJobById(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<JobResponse>> getJobs(
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "0") @PositiveOrZero double minSalary) {
       return assembler.toCollectionModel(
                jobService.searchJobs(location, minSalary).stream()
                        .map(jobMapper::toResponse)
                        .toList())
        .add(linkTo(methodOn(JobHalController.class).getJobs(location, minSalary)).withSelfRel());
       }

    @GetMapping("/paged")
    public PagedModel<EntityModel<JobResponse>> getJobsPage(
            @RequestParam(defaultValue = "0") @PositiveOrZero double minSalary,
            @PageableDefault(size = 5, sort = "id") Pageable pageable,
            PagedResourcesAssembler<JobResponse> pagedAssembler) {
        return pagedAssembler.toModel(jobService.getJobsPage(minSalary, pageable), assembler);
    }
}
