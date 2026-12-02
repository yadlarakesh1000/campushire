package com.campushire.dto;

public record JobResponseV2(Long id, String title, String company, String location, Salary salary) {  // ①

    public record Salary(double amount, String unit, String currency) {   
    }

    public static JobResponseV2 from(JobResponse v1, String currency) {   // ③
        Salary salary = new Salary(v1.salaryLpa(), "LPA", currency);
        return new JobResponseV2(v1.id(), v1.title(), v1.company(), v1.location(), salary);
    }
}