package com.campushire.assembler;

import com.campushire.config.CampusHireProperties;
import com.campushire.controller.JobController;
import com.campushire.controller.JobHalController;
import com.campushire.dto.JobResponse;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class JobModelAssembler implements RepresentationModelAssembler<JobResponse, EntityModel<JobResponse>> { 

    private final CampusHireProperties properties;

    public JobModelAssembler(CampusHireProperties properties) {
        this.properties = properties;
    }

    @Override
    public EntityModel<JobResponse> toModel(JobResponse job) {
        EntityModel<JobResponse> model = EntityModel.of(job,
                linkTo(methodOn(JobHalController.class).getJob(job.id())).withSelfRel(), 
                linkTo(JobController.class).withRel("jobs"));                          
        if (isFeatured(job)) {
            model.add(linkTo(methodOn(JobController.class).getFeaturedJobs()).withRel("featured")); 
        }
        return model;
    }

    private boolean isFeatured(JobResponse job) {
        return properties.featuredCompanies().contains(job.company())
                && job.salaryLpa() >= properties.minSalaryLpa();
    }
}