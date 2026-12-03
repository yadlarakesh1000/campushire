package com.campushire.repository;

import com.campushire.entity.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    @Query("select a from Application a join fetch a.job join fetch a.student where a.student.id = :studentId order by a.id")
    List<Application> findForStudent(@Param("studentId") Long studentId);    

    @EntityGraph(attributePaths = {"student", "job"})                        
    Page<Application> findByJobId(Long jobId, Pageable pageable);
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);         

    long countByJobId(Long jobId);

    @EntityGraph(attributePaths = {"student", "job"})                       
    Page<Application> findByJobIdAndStudentCgpaGreaterThanEqual(Long jobId, double minCgpa, Pageable pageable);
}