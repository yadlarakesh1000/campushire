package com.campushire.dto;

import org.springframework.hateoas.server.core.Relation;

@Relation (itemRelation = "job", collectionRelation = "jobs")  
public record JobResponse(Long id,String title,String company,String location,double salaryLpa) {
  
}
