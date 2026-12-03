package com.campushire.repository;

import com.campushire.entity.Job;
import com.campushire.entity.JobStatus;

import java.util.Collection;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    Page<Job> findBySalaryLpaGreaterThanEqual(double minSalary,Pageable pageable);
    List<Job> findByCompanyInAndSalaryLpaGreaterThanEqual(Collection<String> companies, double minSalary); 

    List<Job> findTop3ByStatusOrderByCreatedAtDescIdDesc(JobStatus status);                                

    Page<Job> findByStatusAndTitleContainingIgnoreCase(JobStatus status, String keyword, Pageable pageable); 
}
