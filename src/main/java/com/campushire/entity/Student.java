package com.campushire.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "students",
        uniqueConstraints = @UniqueConstraint(name = "uk_students_email", columnNames = "email"))   // ①
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Student extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String name;

    @Column(nullable = false, length = 120)
    private String email;

    @Column(nullable = false, length = 10)    
    private String branch;

    private double cgpa;
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)   
    @ToString.Exclude                                                                   
    @EqualsAndHashCode.Exclude
    @Setter(AccessLevel.NONE)                                                           
    private List<Application> applications = new ArrayList<>();

}