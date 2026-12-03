package com.campushire.repository;

import org.springframework.stereotype.Repository;

import com.campushire.dto.JobStatsResponse;

import jakarta.persistence.EntityManager;

@Repository 
public class JobStatsRepository {

    private static final String STATS_JPQL = """
            select new com.campushire.dto.JobStatsResponse(
                count(j), coalesce(avg(j.salaryLpa), 0.0), coalesce(max(j.salaryLpa), 0.0))
            from Job j
            """;                                            

    private final EntityManager entityManager;              

    public JobStatsRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public JobStatsResponse fetchStats() {
        return entityManager.createQuery(STATS_JPQL, JobStatsResponse.class).getSingleResult(); // ④
    }
}
