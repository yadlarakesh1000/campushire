package com.campushire.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SalaryUpdateRequest( @JsonProperty (required = true) @NotNull @Positive @DecimalMax("100.0") Double salaryLpa) {
  
}
