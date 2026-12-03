package com.campushire.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jobs")                         // ①
@Data
@EqualsAndHashCode(callSuper = false)         // ②
@NoArgsConstructor
public class Job extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)   // ③
    private String title;

    @Column(nullable = false, length = 60)
    private String company;

    @Column(nullable = false, length = 80)
    private String location;

    private double salaryLpa;                

    @Enumerated (EnumType.STRING)              
    @Column (nullable = false, length = 20)
    private JobStatus status = JobStatus.OPEN;

    public Job(Long id, String title, String company, String location, double salaryLpa) {   // ⑥
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
        this.salaryLpa = salaryLpa;
    }
}