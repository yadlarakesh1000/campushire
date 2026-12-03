package com.campushire.repository;

import com.campushire.entity.Job;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    Page<Job> findBySalaryLpaGreaterThanEqual(double minSalary,Pageable pageable);
}
