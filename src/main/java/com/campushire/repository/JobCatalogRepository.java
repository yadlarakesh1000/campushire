package com.campushire.repository;

import org.springframework.data.repository.ListPagingAndSortingRepository;

import com.campushire.entity.Job;

public interface JobCatalogRepository extends ListPagingAndSortingRepository<Job,Long> {

  

}
